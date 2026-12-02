-- Customers missing contact information -> Ex. Missing phone number
SELECT custID as "Customer ID"
from Customers
where phoneNum IS NULL;