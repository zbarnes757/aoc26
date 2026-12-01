# aoc26

My [Advent of Code 2026](https://adventofcode.com/2026) solutions, written in Clojure.

## Requirements

- [Clojure CLI](https://clojure.org/guides/install_clojure) (`clojure`)
- [Babashka](https://babashka.org/) (`bb`), only for the `bin/run` helper

## Layout

    src/aoc26/dayNN.clj      one namespace per day, each with a -main
    src/aoc26/utils.clj      shared helpers (e.g. load-input)
    resources/inputs/        puzzle inputs, named day_NN.txt (git-ignored)
    bin/run                  runs a day by number

## Puzzle inputs

Inputs are not committed (see `.gitignore`). Save your input for each day to
`resources/inputs/day_NN.txt`, zero-padded, e.g. `resources/inputs/day_01.txt`.
`aoc26.utils/load-input` reads it from the classpath.

## Usage

Run a day with the helper script, passing the zero-padded day number:

    $ bin/run 01
    Part One: ...
    Part Two: ...

Or directly with the Clojure CLI:

    $ clojure -M -m aoc26.day01

## Adding a day

1. Save the input to `resources/inputs/day_NN.txt`.
2. Create `src/aoc26/dayNN.clj` with `part-one`, `part-two` and a `-main`
   that prints both results (see `src/aoc26/day01.clj`).
3. Run it with `bin/run NN`.

## License

Distributed under the Eclipse Public License version 1.0. See `LICENSE`.
