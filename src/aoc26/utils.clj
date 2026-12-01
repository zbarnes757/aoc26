(ns aoc26.utils
  (:require
   [clojure.java.io :as io]))

(def base-input-path "inputs/day_")

(defn load-input [day]
  (-> (str base-input-path day ".txt")
      io/resource
      slurp))
