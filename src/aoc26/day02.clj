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

(defn travel-waypoints [input]
  (->> (cons 1 (map waypoints input))
       (partition 2 1)
       (map (fn [[from to]]
              (let [d (mod (- to from) 6)]
                (if (zero? d) 6 d))))
       (reduce +)))

(defn part-one [input]
  (travel-waypoints input))

(defn part-two [input]
  (let [counts (frequencies input)]
    (reduce (fn [sum waypoint]
              (+ sum (- (* 6 (counts waypoint 0)) 1))) 1 (keys waypoints))))

(defn -main []
  (println "Part One:" (part-one input))
  (println "Part Two:" (part-two input)))
