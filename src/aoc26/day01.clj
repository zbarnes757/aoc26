(ns aoc26.day01
  (:require
   [aoc26.utils :refer [load-input]]
   [clojure.string :as str]))

(def input (str/split-lines (load-input "01")))

(defn sort-by-frequency [counted-inputs]
  (into (sorted-map-by (fn [key1 key2]
                         (compare [(get counted-inputs key2) key2]
                                  [(get counted-inputs key1) key1])))
        counted-inputs))

(defn multipy-results [results]
  (let [str-nums (keys results)
        nums (map Integer/parseInt str-nums)]
    (reduce * nums)))

(defn part-one [input]
  (->> input
       frequencies
       sort-by-frequency
       (take 3)
       multipy-results))

(defn part-two [input]
  (->> input
       frequencies
       sort-by-frequency
       reverse
       (take 3)
       multipy-results))

(defn -main []
  (println "Part One:" (part-one input))
  (println "Part Two:" (part-two input)))
