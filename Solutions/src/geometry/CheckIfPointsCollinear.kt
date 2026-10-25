package geometry

class CheckIfPointsCollinear {

    /**
     * we pick the first two points p1, p2 to establish a vector p1 -> p2 = (x2-x1, y2-y1)
     * we then iterate the rest of points, for each point we create a vector p1 -> p (x-x1, y-y1)
     * calculate the cross product of these two vectors: (x2 - x1) * (y - y1) != (y2 - y1) * (x - x1)
     * only if the result is 0 should these points in a same line.
     */
    fun checkStraightLine(coordinates: Array<IntArray>): Boolean {
        if (coordinates.size <= 2) return true
        val x1 = coordinates[0][0]
        val y1 = coordinates[0][1]
        val x2 = coordinates[1][0]
        val y2 = coordinates[1][1]

        for (i in 2 until coordinates.size) {
            val x = coordinates[i][0]
            val y = coordinates[i][1]
            // establish two vectors p1 -> p2 and p1 - p
            // vector1 p1 -> p2 (x2 - x1) (y2 - y1)
            // vector2 p1 -> p (x - x1) (y - y1)
            // calculate cross product of these two vectors
            // result == 0 means these points are in the same line, same or opposite direction
            // result < 0 vector2 Clockwise turn relative to vector1
            // result > 0 vector2 Counterclockwise turn relative to vector1
            if ((x2 - x1) * (y - y1) != (y2 - y1) * (x - x1)) return false
        }

        return true
    }
}
