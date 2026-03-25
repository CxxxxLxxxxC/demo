【本地图片使用说明】

方式一：使用 deploy-images.bat 自动部署（推荐）
1. 将图片放在 demo 目录下，按车型命名：
   大众帕萨特.jpg  大众朗逸.jpg  丰田凯美瑞.jpg  丰田卡罗拉.jpg
   本田雅阁.jpg    本田思域.jpg  宝马3系.jpg    宝马5系.jpg
   奔驰C级.jpg     奔驰E级.jpg
2. 双击运行 demo 目录下的 deploy-images.bat
3. 若数据库已有车辆，执行 update-car-images.sql 更新路径

方式二：手动放置
1. 将图片放入此文件夹（car-rental-frontend/public/images/）
2. 在管理后台「车辆管理」→ 编辑车辆 → 主图URL 填写 /images/文件名
