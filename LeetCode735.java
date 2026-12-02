
/*
                    735. Asteroid Collision (Midium level )

We are given an array asteroids of integers representing asteroids in a row. The indices of the asteroid in the array represent their relative position in space.

For each asteroid, the absolute value represents its size, and the sign represents its direction (positive meaning right, negative meaning left). Each asteroid moves at the same speed.

Find out the state of the asteroids after all collisions. If two asteroids meet, the smaller one will explode. If both are the same size, both will explode. Two asteroids moving in the same direction will never meet.

 

Example 1:

Input: asteroids = [5,10,-5]
Output: [5,10]
Explanation: The 10 and -5 collide resulting in 10. The 5 and 10 never collide.
Example 2:

Input: asteroids = [8,-8]
Output: []
Explanation: The 8 and -8 collide exploding each other.
Example 3:

Input: asteroids = [10,2,-5]
Output: [10]
Explanation: The 2 and -5 collide resulting in -5. The 10 and -5 collide resulting in 10.
Example 4:

Input: asteroids = [3,5,-6,2,-1,4]​​​​​​​
Output: [-6,2,4]
Explanation: The asteroid -6 makes the asteroid 3 and 5 explode, and then continues going left. On the other side, the asteroid 2 destroys -1. Since 2 and 4 are both moving right, they never collide.
 */
// This problem are solved by stack pattern -- Lifo Orgering 

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        // Create Stack 
        Deque<Integer> st = new ArrayDeque<>();
        // travel asteroids 
        for(int ast : asteroids){
            // condition check ast >= 0
            if(ast >=0){
                st.push(ast);
            }else{
                // 2 casee 
                // directly insert kar do no neede additin check 
                // Additional check karo and value compare and explode
                if(st.isEmpty()){
                    st.push(ast);
                }
                else if(!st.isEmpty() && st.peek() < 0){
                    st.push(ast);
                }
                else{
                    // ist entity +v -- st.peek()
                    // 2nd entity -v -- ast 
                    // collison hoga to isse distroy karna hoga 
                    // destroy naam ka boolean lo 
                    boolean dest = false;
                    while(!st.isEmpty() && ast < 0 && st.peek() > 0){
                        if(st.peek() < -ast){
                            st.pop();
                            continue;

                        }else if(st.peek() > -ast){
                        
                            
                          // ast distroy ho jayega 
                                dest = true;
                                // iske baad break kar do 
                                break;
                            }
                            else{
                               // if(st.peek() == -ast)
                                    // dono destroy honge 
                                    st.pop();
                                    dest = true;
                                    // no need to check another element 
                                    break;
                                

                            }

                        }
                        if(dest == false){
                            st.push(ast);
                        }
                    }
                }
            }

            // Ab mujhe answer store karna array format mai 
            int [] ans = new int[st.size()];
            for(int i = st.size()-1;i >=0; i--){
                ans[i] = (st.peek());
                st.pop();
            }
            return ans;
        }
    }
    //Time Complexity: O(n)
    //Space Complexity: O(n)
    