class Program_3 {
    public static void main(String[] args) {
        int[] arr = new int[args.length];

        for(int i=0; i<args.length; i++)
        {
            arr[i] = Integer.parseInt(args[i]);
        }

        for(int i=0; i<arr.length; i++)
        {
            System.out.print(arr[i]+",");
        }
    }
}
