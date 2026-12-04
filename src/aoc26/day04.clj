(ns aoc26.day04
  (:require
   [aoc26.utils :refer [load-input]]
   [clojure.string :as str]))

(def input (->> "04"
                load-input
                str/trim
                str/split-lines))

(defn column [string offset step]
  (take-nth step (drop offset string)))

(defn column-ok? [col]
  (<= (count (set (remove #{\?} col))) 1))

(defn period-valid? [string i]
  (every? #(column-ok? (column string % i)) (range i)))


(defn min-program [line]
  (or (some #(when (period-valid? line %) %)
            (range 1 (count line)))
      (count line)))

(defn part-one [lines]
  (transduce (map min-program) + lines))

(defn part-two [lines]
  (min-program (str/join lines)))

(defn -main []
  (println "Part One:" (part-one input))
  (println "Part Two:" (part-two input)))
