#lang racket

(define (my-sum lst)
  (foldl + 0 lst))

(my-sum '(1 2 3 4 5))
