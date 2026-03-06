-- q1
delimiter ##
create procedure p1(in num int)
begin
	if num > 0 then
		select "Positive" as result;
	elseif num < 0 then 
		select "Negetive" as result;
	else
		select 'Zero' as result;
	end if;
end ##

call p1(9);
call p1(-89);
call p1(0);


