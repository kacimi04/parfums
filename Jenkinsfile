pipeline{
    agent none
      stages{
      stage("build"){
    agent {
    docker { image 'maven:3.9.9-eclipse-temurin-21' }
}
       steps{
      sh 'mvn clean compile pakages'
}

      }
      stage("build docker"){
       steps{
    echo "build docker"

}
     }

     stage ("deploy"){
steps{

    echo  "deploy"
}
}
}
}