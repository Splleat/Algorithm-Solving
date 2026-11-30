import java.util.*;

class Solution {
    public int[] solution(int[] answers) {
        int[] giveUp1 = new int[]{1, 2, 3, 4, 5};
        int[] giveUp2 = new int[]{2, 1, 2, 3, 2, 4, 2, 5};
        int[] giveUp3 = new int[]{3, 3, 1, 1, 2, 2, 4, 4, 5, 5};
        
        List<Student> s = new ArrayList<>();
        Student s1 = new Student(1, 0);
        Student s2 = new Student(2, 0);
        Student s3 = new Student(3, 0);
        
        s.add(s1);
        s.add(s2);
        s.add(s3);
        
        for (int i = 0; i < answers.length; i++) {
            int a = answers[i];
            
            if (giveUp1[i % giveUp1.length] == a) {
                s1.score++;
            }
            if (giveUp2[i % giveUp2.length] == a) {
                s2.score++;
            }
            if (giveUp3[i % giveUp3.length] == a) {
                s3.score++;
            }
        }
        
        Collections.sort(s);
        
        int highestScore = s.getFirst().score;
        
        s.removeIf(v -> v.score < highestScore);
        
        return s.stream()
            .mapToInt(v -> v.number)
            .toArray();
    }
    
    class Student implements Comparable<Student> {
        public int number;
        public int score;
        
        Student(int number, int score) {
            this.number = number;
            this.score = score;
        }
        
        @Override
        public int compareTo(Student other) {
            if (score == other.score) {
                Integer.compare(number, other.number);
            }
            
            return Integer.compare(other.score, score);
        }
    }
}