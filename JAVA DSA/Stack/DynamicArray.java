package Stack;

public class DynamicArray extends CustomStack {
    public DynamicArray(){
        super();
    }

    public DynamicArray(int size){
            super(size);
    }

        @Override
        public boolean push(int item){
            if(this.isFull()){
                //double Array size

                int[] temp = new int[data.length * 2];
                //copy all previous items in new data
                for(int i = 0; i < data.length; i++){
                    temp[i] = data[i];
                }
                data = temp;
            }
            // at this time we knoq that array is full
            // inseet item;

            return super.push(item);
        }

    }
