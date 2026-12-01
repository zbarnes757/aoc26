(ns aoc26.day01
  (:require
   [aoc26.utils :refer [load-input]]
   [clojure.string :as str]))

(def input (map parse-long (str/split-lines (load-input "01"))))

(defn ranked [cmp input]
  (->> input
       frequencies
       (sort-by (juxt val key) cmp)))

(defn product-of-top [n entries]
  (transduce (comp (take n) (map key)) * 1 entries))

(defn part-one [input]
  (product-of-top 3 (ranked #(compare %2 %1) input)))

(defn part-two [input]
  (product-of-top 3 (ranked compare input)))

(defn -main []
  (println "Part One:" (part-one input))
  (println "Part Two:" (part-two input)))
