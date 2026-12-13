import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class CarQueue {
	//Holds the directions
	private Queue<Integer> queue;
	private Random random;

	public CarQueue()
	{
		queue = new LinkedList<Integer>();
		random = new Random();

		//Start with 6 numbers so cars have something to take right away
		queue.add(2);
		queue.add(1);
		queue.add(2);
		queue.add(0);
		queue.add(3);
		queue.add(1);
	}

	//Adds 0,1,2 or 3 to queue (0 = up, 1 = down, 2 = right, 3 = left)
	public void addToQueue()
	{
		class AddRunnable implements Runnable
		{
			public void run()
			{
				try
				{
					//Keep adding forever
					while(true)
					{
						//0 to 3
						int direction = random.nextInt(4);
						//Lock so cars cant take at the same time
						synchronized(queue)
						{
							queue.add(direction);
						}
						//Wait half a sec
						Thread.sleep(500);
					}
				}
				catch(InterruptedException e)
				{
				}
			}
		}

		AddRunnable r = new AddRunnable();
		Thread t = new Thread(r);
		t.start();
	}

	public Integer deleteQueue()
	{
		synchronized(queue)
		{
			//Nothing in there right now
			if(queue.isEmpty())
			{
				return null;
			}
			else
			{
				//Take the first one out
				return queue.remove();
			}
		}
	}
}