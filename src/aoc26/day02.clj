(ns aoc26.day02
  (:require
   [aoc26.utils :refer [load-input]]
   [clojure.string :as str]))

(def input (str/split (str/trim (load-input "02")) #""))

(def waypoints
  {"r" 1
   "o" 2
   "y" 3
   "g" 4
   "b" 5
   "v" 6})

(def current-position (atom 1))

(defn travel-waypoints [input]
  (reset! current-position 1)
  (reduce (fn [sum next-waypoint]
            (let [next-position (get waypoints next-waypoint)]
              (cond
                (= next-position @current-position)
                (+ sum 6)
                (> next-position @current-position)
                (let [new-sum (+ sum (- next-position @current-position))]
                  (reset! current-position next-position)
                  new-sum)
                :else (let [new-sum (+ sum (- 6 @current-position) next-position)]
                        (reset! current-position next-position)
                        new-sum)))) 0 input))

(defn part-one [input]
  (travel-waypoints input))

(defn part-two [input]
  (let [counts (frequencies input)]
    (reduce (fn [sum waypoint]
              (if (contains? counts waypoint)
                (+ sum (- (* 6 (get counts waypoint)) 1))
                (- sum 1))) 1 ["r" "v" "b" "g" "y" "o"])))

(defn -main []
  (println "Part One:" (part-one input))
  (println "Part Two:" (part-two input)))
