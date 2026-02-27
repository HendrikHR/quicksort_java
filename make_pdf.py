import csv
from collections import defaultdict
import matplotlib.pyplot as plt
from matplotlib.backends.backend_pdf import PdfPages

CSV_FILE = "results.csv"
OUT_PDF = "quicksort_benchmarks.pdf"

# data[scenario][pivot] -> list of (n, comparisons)
data = defaultdict(lambda: defaultdict(list))

with open(CSV_FILE, newline="", encoding="utf-8") as f:
    reader = csv.DictReader(f)
    for row in reader:
        scenario = row["scenario"]
        n = int(row["n"])
        pivot = row["pivotStrategy"]
        comparisons = int(row["comparisons"])
        data[scenario][pivot].append((n, comparisons))

# ordenar por n
for sc in data:
    for pv in data[sc]:
        data[sc][pv].sort(key=lambda x: x[0])

with PdfPages(OUT_PDF) as pdf:
    for scenario in data:
        plt.figure()
        for pivot in sorted(data[scenario].keys()):
            xs = [n for n, c in data[scenario][pivot]]
            ys = [c for n, c in data[scenario][pivot]]
            plt.plot(xs, ys, marker="o", label=pivot)

        plt.title(f"QuickSort - Comparaciones vs n ({scenario})")
        plt.xlabel("n (tamaño del arreglo)")
        plt.ylabel("Comparaciones")
        plt.legend()
        plt.grid(True, linestyle="--", linewidth=0.5)
        pdf.savefig()
        plt.close()

print(f"PDF generado: {OUT_PDF}")