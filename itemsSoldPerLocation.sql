-- Most Sold Items total and per location
SELECT Stock.locID as "Location", count(Stock.itemNum) as "Items Sold"
from Stock, OrderDetails
where Stock.itemNum = OrderDetails.itemNum AND 
Stock.locID = OrderDetails.locID
group by Stock.locID
order by count(Stock.itemNum) desc;