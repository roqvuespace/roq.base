(ns roqbase.core
  (:gen-class)
  (:require [roqbase.utils.copyright :as cpr])
  )

(defn -main
  [& args]
  (println "Roqvue - Information")
  (println "RoqBase: The controller for the Roqvue ground basis.")
  (println "RoqBase Version: 0.0.1")
  (cpr/cpr)
  )
