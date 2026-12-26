# Keep Kotlin serialization metadata and widget playlist entries.
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** { *** Companion; }
-keepclasseswithmembers class kotlinx.serialization.json.** { kotlinx.serialization.KSerializer serializer(...); }
-keep,includedescriptorclasses class dev.lullakhau.quartz.widget.**$$serializer { *; }
-keepclassmembers class dev.lullakhau.quartz.widget.** { *** Companion; }
