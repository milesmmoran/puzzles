#lang racket

(define (my-min lst)
  (foldl min (car lst) lst))

(my-min '(1 2 3 4 5))
