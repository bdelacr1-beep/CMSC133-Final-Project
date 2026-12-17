package farmManager;

import java.util.ArrayList;
import java.util.Comparator;

public class MediaRentalManager implements MediaRentalManagerInt {
	private ArrayList<Animal> animalList;
	private ArrayList<Person> peopleList;
	public MediaRentalManager() {
		mediaList=new ArrayList<>();
		customerList=new ArrayList<>();
	}
	//adds a customer and automatically sorts
	@Override
	public void addCustomer(String name, String address, String plan) {
		customerList.add(new Customer(name, address, plan));
		customerList.sort(Comparator.comparing(Customer::getName));
	}
	//adds a  movie and automatically sorts
	@Override
	public void addMovie(String title, int copiesAvailable, String rating) {
		mediaList.add(new Movie(title, copiesAvailable, rating));
		mediaList.sort(null);
	}

	//adds an album and automatically sorts
	@Override
	public void addAlbum(String title, int copiesAvailable, String artist, String songs) {
		mediaList.add(new Album(title, copiesAvailable, artist, songs));
		mediaList.sort(null);
	}
	
	//sets the limited plan limit
	@Override
	public void setLimitedPlanLimit(int value) {
		limitPlanLimit=value;
	}
	//prints out customer info
	@Override
	public String getAllCustomersInfo() {
		String cList="***** Customers' Information *****\n";
		for(Customer c: customerList) {
			cList+=c;
			cList+="\n";
		}
		return cList;
	}
	//prints out media info
	@Override
	public String getAllMediaInfo() {
		String mList="***** Media Information *****\n";
		for(Media m: mediaList) {
			mList+=m;
			mList+="\n";
		}
		return mList;
	}

	@Override
	//adds media to queue, creates a  reference to interest queue and traverses it to ensure media is not already included
	public boolean addToQueue(String customerName, String mediaTitle) {
		ArrayList<String> existingQueue;
		for(Customer c:customerList) {
			if(c.getName().equals(customerName)) {
				existingQueue=c.getInterestQueue();
				for(int i=0;i<existingQueue.size();i++){
					if(existingQueue.get(i).equals(mediaTitle)) {
						return false;
					}
				}
				c.addToInterestQueue(searchMedia(mediaTitle, null, null, null));
			}
		}
		return true;
	}

	@Override
	//removes media, modified from add to queue, simply removing and returning true when the innermost if statement is met
	public boolean removeFromQueue(String customerName, String mediaTitle) {
		ArrayList<String> existingQueue;
		for(Customer c:customerList) {
			if(c.getName().equals(customerName)) {
				existingQueue=c.getInterestQueue();
				for(int i=0;i<existingQueue.size();i++){
					if(existingQueue.get(i).equals(mediaTitle)) {
						c.removeFromInterestQueue(i);
						return true;
					}
				}
			}
		}
		return false;
	}
	//genuine mess
	//in order to iterate safely, uses a copy of the original interest queue and only increases i
	//after the mediaList is fully searched
	//after a match, the loop for media list breaks and then i increases allowing it to search again
	//this took way longer than it had any right to
	@Override
	public String processRequests() {
		String processed ="";
		for(Customer c:customerList) {
			ArrayList<String> interestQueue=new ArrayList<>(c.getInterestQueue());
			if(c.getPlan()=="UNLIMITED") {
				int i=0;
				while(i<interestQueue.size()) {
				 for(int z=0;z<mediaList.size();z++) {
					 if(mediaList.get(z).getTitle().equals(interestQueue.get(i))) {
						 if(mediaList.get(z).getCopies()>0) {
							 c.addToRentedQueue(mediaList.get(z).getTitle());
							 processed+="Sending " +mediaList.get(z).getTitle() + " to " + c.getName()+"\n";
							 mediaList.get(z).setCopies(-1);
							 this.removeFromQueue(c.getName(), mediaList.get(z).getTitle());
							 break;
						 	}
					 	}
				 	}i++;
				}
			}if(c.getPlan()=="LIMITED") {
				int i=0;
				while(i<interestQueue.size()) {
					 for(int z=0;z<mediaList.size();z++) {
						 if(mediaList.get(z).getTitle().equals(interestQueue.get(i))) {
							 if(mediaList.get(z).getCopies()>0) {
								 if(c.getRentedQueue().size()<limitPlanLimit) {
									 c.addToRentedQueue(mediaList.get(z).getTitle());
									 processed+="Sending " +mediaList.get(z).getTitle() + " to " + c.getName()+"\n";
									 mediaList.get(z).setCopies(-1);
									 this.removeFromQueue(c.getName(), mediaList.get(z).getTitle());
									 break;
								 }
							 }
						 }
					 }i++;
				}
			}
		}
		return processed;
	}
	//creates a copy array, searches for the media in the rented queue, if it finds it
	//then it removes it and also searches mediaList for it and adds a copy
	@Override
	public boolean returnMedia(String customerName, String mediaTitle) {
		ArrayList<String> existingQueue;
		for(Customer c:customerList) {
			System.out.println(c.getName());
			if(c.getName().equals(customerName)) {
				existingQueue= new ArrayList<>(c.getRentedQueue());
				for(int i=0;i<existingQueue.size();i++){
					if(existingQueue.get(i).equals(mediaTitle)) {
						for(Media m:mediaList) {
							if(m.getTitle().equals(mediaTitle)) {
								m.setCopies(1);
							}
						}
						c.removeFromRentedQueue(i);
						return true;
					}
				}
			}
		}
		return false;
	}
	//sets every boolean to false by default just so they're defined, then redefines them based on if
	//media is a movie or album
	@Override
	public ArrayList<String> searchMedia(String title, String rating, String artist, String songs) {
		ArrayList<String> filteredList= new ArrayList<>();
		boolean ratingMatch=false;
		boolean artistMatch=false;
		boolean songsMatch=false;
		boolean titleMatch=false;
		for(Media m: mediaList) {
			if(m instanceof Movie) {
				Movie movie=(Movie)m;
				titleMatch=(title==null||title.equalsIgnoreCase(m.getTitle()));
				ratingMatch=(rating==null||rating.equalsIgnoreCase(movie.getRating()));
				artistMatch=(artist==null);
				songsMatch=(songs==null);
			}else if(m instanceof Album) {
				titleMatch=(title==null||title.equalsIgnoreCase(m.getTitle()));
				Album album=(Album)m;
				String[]list = album.getSongs().split(", ");
				artistMatch=(artist==null||artist.equalsIgnoreCase(album.getArtist()));
				ratingMatch=(rating==null);
				if(songs!=null) {
					for(int i=0; i<list.length;i++) {
						songsMatch=(songs.equalsIgnoreCase(list[i]));
					}
				}else {
					songsMatch=(songs==null);
				}
			}
			if(ratingMatch&&artistMatch&&songsMatch&&titleMatch) {
				filteredList.add(m.getTitle());
			}
		}
		return filteredList;
	}

}
