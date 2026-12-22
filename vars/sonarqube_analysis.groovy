def call(String SonarQubeTools, String Projectname, String ProjectKey){
  withSonarQubeEnv("${SonarQubeTools}"){
      sh "$SONAR_HOME/bin/sonar-scanner -Dsonar.projectName=${Projectname} -Dsonar.projectKey=${ProjectKey} -Dsonar.java.binaries=. -X"
  }
}
