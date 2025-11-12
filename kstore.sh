rm -fv *.keystore*
rm -fv bin/classes.dex
rm -fv bin/*.signed.*
rm -fv bin/*.unsigned.*
rm -fv bin/*.apk
rm -fv src/net/murat/nrw/R.java
rm -rfv obj/*
rm -rfv obj/net

keytool -genkey -alias Nrw.keystore -keyalg RSA -validity 100000 -dname "CN=Murat inan, OU=Freelance, O=Traductor, S=Sivas, C=TR" -keystore Nrw.keystore -storepass yourPassw -keypass yourPassw

keytool -importkeystore -srckeystore Nrw.keystore -destkeystore Nrw.keystore -deststoretype pkcs12
