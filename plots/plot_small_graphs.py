import pandas as pd
import matplotlib.pyplot as plt

# Загружаем CSV
data = pd.read_csv("../summary.csv")  # если файл в корне проекта
# data = pd.read_csv("summary.csv")   # если в той же папке, где этот скрипт

# Фильтруем только small-графы (id 1–5)
small_graphs = data[data["graph_id"].between(1, 5)]

# Рисуем сравнение времени выполнения
plt.figure(figsize=(8, 5))
plt.plot(small_graphs["graph_id"], small_graphs["prim_ms"], marker="o", label="Prim")
plt.plot(small_graphs["graph_id"], small_graphs["kruskal_ms"], marker="s", label="Kruskal")
plt.title("Execution Time for Small Graphs (IDs 1–5)")
plt.xlabel("Graph ID")
plt.ylabel("Time (ms)")
plt.legend()
plt.grid(True)
plt.tight_layout()
plt.show()

# Рисуем сравнение количества операций
plt.figure(figsize=(8, 5))
plt.plot(small_graphs["graph_id"], small_graphs["prim_ops"], marker="o", label="Prim")
plt.plot(small_graphs["graph_id"], small_graphs["kruskal_ops"], marker="s", label="Kruskal")
plt.title("Operation Count for Small Graphs (IDs 1–5)")
plt.xlabel("Graph ID")
plt.ylabel("Operations")
plt.legend()
plt.grid(True)
plt.tight_layout()
plt.show()
