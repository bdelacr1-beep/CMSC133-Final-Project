This project is largely a rehash of the MediaManager project from earlier in the year, although being farm themed rather than being based off of a rental store.
The project allows one to set up farmhands, customers, and animals, and have them interact with each other in various ways.
The program should be imported into Eclipse or another Java IDE in order to run.

Farmhands:
The main point of interaction within the program, farmhands can collect items from animals as well as sell items to customers and gain money.

Customers:
Are loaded in with a certain amount of eggs and milk bottles in their inventory, when using sellGoods, they will buy eggs and milk until either the farmhand runs out of one or the other,
or their order as defined by the method parameters is filled. Will lose money on every purchase. They can have infinite money, but I'm considering that debt to the farm since I don't feel like 
adding a proper check to stop them from buying milk into bankruptcy.

Animals:
Only exist as a source of goods. They don't have functionality to actually create goods on their own, they are simply created with a certain amount of eggs/milk for farmhands to collect.

The idea of this project changed a good bit from the proposal. The initial proposal was more focused on the animals, the idea being focused on taking care of them, but I decided to shift focus
to something more similar to a marketplace.

Most of the challenges I faced were during the process of development were from the initial creation of the methods for MediaRentalManager, which is where most of the things
I've learned are from, as well as the bugs I want to discuss.

MediaRentalManager gave me a lot of trouble, and it helped me learn some great problem solving skills. For example, the processRequests method gave me a lot of trouble due to the removal from
the array it was currently traversing, and it ended up leading me to using external resources to identify why the problem was happening and what I could do to fix it. Ultimately, the solution
I went with was using a while loop and only increasing the loop variable after the innermost loop had already made sure the object at the index was either removed, or something that didn't
need to be removed, ensuring that it would reiterate at the same index if something was removed.

I also took some methods from PhotoManager, which also gave me some trouble with its usage of longs. Although not relevant to this project, again, there were no significant bugs and it is 
tangentially related. The Photo compareTo method gave me trouble due to the rounding errors the longs ran into. I was unable to use .toIntExact as it would cause throws that I didn't want, so
I had to instead figure out a different way to round it. I ended up using math.max and math.min to round the long into something I could work with, and then casting the result as an int so that
I could properly use it for comparison for dates.

Test Plan

I don't intend for the tests for this project to be too lengthy, as there aren't too many methods to test anyways. I plan to test collectGoods for if it uses the recursive method I implemented
properly, as well as sellGoods to ensure that goods are sold properly based on farmhand inventory  (though not the size of the customer's wallets).

