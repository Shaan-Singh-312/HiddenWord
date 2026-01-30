void main() {
    IO.println("--- test 1 ---");
    HiddenWord puzzle = new HiddenWord("HARPS");
    IO.println(puzzle.getHint("AAAAA"));
    IO.println(puzzle.getHint("HELLO"));
    IO.println(puzzle.getHint("HEART"));
    IO.println(puzzle.getHint("HARMS"));
    IO.println(puzzle.getHint("HARPS"));
    IO.println("--- test 2 ---");
    puzzle = new HiddenWord("TANGERINE");
    IO.println(puzzle.getHint("EXPERTISE"));
    IO.println(puzzle.getHint("PARALYZED"));
    IO.println(puzzle.getHint("LIFEHACKS"));
    IO.println(puzzle.getHint("ERINETANG"));
    IO.println(puzzle.getHint("NNNNNNNNN"));
    IO.println(puzzle.getHint("LLLLLLLLL"));
    IO.println(puzzle.getHint("TYNGEREIN"));
    IO.println(puzzle.getHint("TANGERINE"));

}
