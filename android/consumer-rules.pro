# Applied to the app that includes this module when R8 shrinks it.
# Gson reads and writes the activity log and the learner by field name, through reflection,
# so their classes and fields must keep their names.
-keep class com.personalizationkit.** { *; }
-keepattributes Signature, *Annotation*
