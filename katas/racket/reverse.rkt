#lang racket

(define (my-rev lst)
  (foldl cons '() lst))

(my-rev '(1 2 3))
