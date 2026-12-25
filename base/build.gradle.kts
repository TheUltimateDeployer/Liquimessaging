dependencies {
    api(platform(libs.spring.bom))
    api(libs.spring.context)
    api(libs.spring.jms)
    api(libs.jakarta.jms)
    api(libs.jakarta.xml.bind)

    implementation(libs.commons.lang)

    runtimeOnly(libs.jaxb.runtime)
}
