dependencies {
    implementation(project(":base"))

    testImplementation(libs.spring.oxm)
    testImplementation(libs.spring.test)
    testImplementation(libs.activemq.broker)
    testImplementation(libs.activemq.client)

    testRuntimeOnly(libs.activemq.kahadb)
    testRuntimeOnly(libs.slf4j.simple)
}
