using System;
using System.Collections.Generic;

public class Program
{
    public static void Main(string[] args)
    {
        string text = ReadInput(args);
        string[] words = SplitIntoWords(text);

        int totalWords = words.Length;
        int uniqueWords = CountUnique(words);

        Console.WriteLine($"Total words: {totalWords}");
        Console.WriteLine($"Unique words: {uniqueWords}");
    }

    static string ReadInput(string[] args)
    {
        if (args.Length > 0)
        {
            return string.Join(" ", args);
        }

        string data = Console.In.ReadToEnd();
        return data.Replace("\r\n", "\n").Replace("\n", " ");
    }

    static string[] SplitIntoWords(string text)
    {
        // TODO: handle multiple spaces, punctuation, and case normalization.
        return text.Split(' ');
    }

    static int CountUnique(string[] words)
    {
        // TODO: ignore empty tokens and handle case-insensitive counting.
        HashSet<string> unique = new HashSet<string>();
        foreach (string word in words)
        {
            unique.Add(word);
        }
        return unique.Count;
    }
}
