


input_file = '/home/zixian/PycharmProjects/Multigraph_match/data/data_source/dataset_bigclonebench/clone_labels.txt'



output_file = "/home/zixian/PycharmProjects/Multigraph_match/data/data_source/dataset_bigclonebench/clone_labels_modified.txt"

with open(input_file, "r") as f_in, open(output_file, "w") as f_out:
    for line in f_in:
        parts = line.strip().split(",")
        # replace the second "0" (column index 5)
        if len(parts) > 5 and parts[5] == "0":
            parts[5] = "Non_Clone"
        f_out.write(",".join(parts) + "\n")

print("✅ Done! Modified file saved as", output_file)
