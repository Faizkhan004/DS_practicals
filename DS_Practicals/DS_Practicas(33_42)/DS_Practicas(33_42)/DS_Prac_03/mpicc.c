#include <stdio.h>
#include <mpi.h>

int main(int argc, char *argv[])
{
    int rank, size, i;
    int num[20], local[5];
    int local_sum = 0, total_sum = 0;

    MPI_Init(&argc, &argv);
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);
    MPI_Comm_size(MPI_COMM_WORLD, &size);

    // Initialize array (only rank 0 needs this)
    if (rank == 0)
    {
        for (i = 0; i < 20; i++)
            num[i] = i + 1;
    }

    // Scatter data (send 5 elements to each process)
    MPI_Scatter(num, 5, MPI_INT, local, 5, MPI_INT, 0, MPI_COMM_WORLD);

    // Calculate local sum
    for (i = 0; i < 5; i++)
        local_sum += local[i];

    printf("Local sum at rank %d = %d\n", rank, local_sum);

    // Gather all sums at root
    MPI_Reduce(&local_sum, &total_sum, 1, MPI_INT, MPI_SUM, 0, MPI_COMM_WORLD);

    if (rank == 0)
        printf("Final Sum = %d\n", total_sum);

    MPI_Finalize();
    return 0;
}