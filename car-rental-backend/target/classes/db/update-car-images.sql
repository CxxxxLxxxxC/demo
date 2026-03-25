-- 根据文件名更新车辆图片路径（执行 deploy-images.bat 复制图片后运行此脚本）

UPDATE car SET image_url='/images/大众帕萨特.jpg' WHERE brand='大众' AND model='帕萨特';
UPDATE car SET image_url='/images/大众朗逸.jpg' WHERE brand='大众' AND model='朗逸';
UPDATE car SET image_url='/images/丰田凯美瑞.jpg' WHERE brand='丰田' AND model='凯美瑞';
UPDATE car SET image_url='/images/丰田卡罗拉.jpg' WHERE brand='丰田' AND model='卡罗拉';
UPDATE car SET image_url='/images/本田雅阁.jpg' WHERE brand='本田' AND model='雅阁';
UPDATE car SET image_url='/images/本田思域.jpg' WHERE brand='本田' AND model='思域';
UPDATE car SET image_url='/images/宝马3系.jpg' WHERE brand='宝马' AND model='3系';
UPDATE car SET image_url='/images/宝马5系.jpg' WHERE brand='宝马' AND model='5系';
UPDATE car SET image_url='/images/奔驰C级.jpg' WHERE brand='奔驰' AND model='C级';
UPDATE car SET image_url='/images/奔驰E级.jpg' WHERE brand='奔驰' AND model='E级';
