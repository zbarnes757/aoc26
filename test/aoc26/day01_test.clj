(ns aoc26.day01-test
  (:require [aoc26.day01 :as day01]
            [clojure.test :refer [deftest is testing]]))

(deftest part-one-test
  (testing "real input"
    (is (= (day01/part-one day01/input) 182499840))))

(deftest part-two-test
  (testing "real input"
    (is (= (day01/part-two day01/input) 138043584))))
