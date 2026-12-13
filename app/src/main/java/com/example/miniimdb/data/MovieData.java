package com.example.miniimdb.data;

import com.example.miniimdb.R;

import com.example.miniimdb.models.Movie;
import com.example.miniimdb.models.Actor;

import java.util.ArrayList;

public class MovieData {

    //privremena slika
    private static final int PLACEHOLDER_IMAGE=
            android.R.drawable.ic_menu_gallery;

    //kreiranje glumaca
    private static ArrayList<Actor> createActors(String...names){
        ArrayList<Actor>actors = new ArrayList<>();

        for(String name: names) {
            actors.add(new Actor(name, PLACEHOLDER_IMAGE));
        }
        return actors;
    }

    //kreiranje filmova

    public static ArrayList<Movie> getMovies(){
        ArrayList<Movie> movies = new ArrayList<>();

        movies.add(new Movie(
                "Dune: Part two", "Sci-Fi / Adventure", 8.5, "Paul Atreides udružuje se s Fremenima kako bi se suočio sa sudbinom." + "Njegov put donosi velike bitke i teške odluke.",
                R.drawable.dune_poster,
                new ArrayList<Actor>() {{
                    add(new Actor("Timothee Chalamet", R.drawable.timothee));
                    add(new Actor("Zendaya", R.drawable.zendaya));
                    add(new Actor("Rebecca Ferguson", R.drawable.rebecca));
                    add(new Actor("Austin Butler", R.drawable.austin));
                    add(new Actor("Florence Pugh", R.drawable.florence));
                }}

        ));

        movies.add(new Movie(
                "Oppenheimer", "Drama/History", 8.3, "Film prati život fizičara J. Roberta Oppenheimera"
                + "Prikazuje njegovu ulogu u razvoju atomske bombe.",
                R.drawable.oppenheimer_poster,
                new ArrayList<Actor>() {{
                    add(new Actor("Cillian Murphy", R.drawable.cillian));
                    add(new Actor("Emily Blunt", R.drawable.emily));
                    add(new Actor("Robert Downey Jr.", R.drawable.robert));
                    add(new Actor("Matt Damon", R.drawable.matt));
                    add(new Actor("Florence Pugh", R.drawable.florence));
                }}
        ));

        movies.add(new Movie(
                "Barbie", "Comedy/Fantasy", 6.8, "Barbie napušta svoj savršeni svijet i odlazi u stvarni svijet." + "Tamo otkriva mnogo toga o sebi i ljudima.",
                R.drawable.barbie_poster,
                new ArrayList<Actor>() {{
                    add(new Actor("Margot Robbie", R.drawable.margot));
                    add(new Actor("Ryan Gosling", R.drawable.ryan));
                    add(new Actor("America Ferrera", R.drawable.america));
                    add(new Actor("Kate McKinnon", R.drawable.kate));
                    add(new Actor("Will Ferrell", R.drawable.will));
                }}
        ));

        movies.add(new Movie(
                "Spider-Man: Across the Spider-Verse", "Animation / Action", 8.6, "Miles Morales putuje kroz različite univerzume." + "Upoznaje nove Spider-Man junake i suočava se s velikim izazovima.",
                R.drawable.spiderman_poster,
                new ArrayList<Actor>() {{
                    add(new Actor("Shameik Moore", R.drawable.shameik));
                    add(new Actor("Hailee Steinfeld", R.drawable.hailee));
                    add(new Actor("Brian Tyree Henry", R.drawable.brian));
                    add(new Actor("Jake Johnson", R.drawable.jake));
                    add(new Actor("Oscar Isaac", R.drawable.oscar));
                }}
        ));

        movies.add(new Movie(
                "Top Gun: Maverick", "Action/Drama", 8.2, "Maverick se vraća kao instruktor elitnih pilota" + "Mora pripremiti mladu ekipu za izuzetno zahtjevnu misiju",
                R.drawable.topgun_poster,
                createActors("Tom Cruise", "Miles Teller", "Jennifer Connelly", "Glen Powell", "Jon Hamm")

        ));

        movies.add(new Movie(
                "Avatar: The Way of Water", "Sci-Fi Adventure", 7.5, "Jake Sully i njegova porodica pokušavaju zaštititi svoj dom" + "Pronalaze utočište među novim plemenom na Pandori",
                R.drawable.avatar_poster,
                createActors("Sam Worthington", "Zoe Saldana", "Sigourney Weaver", "Stephen Lang", "Kate Winslet")

        ));

        movies.add(new Movie(
                "Everything Everywhere All at Once", "Action / Fantasy", 7.7, "Jedna žena otkriva da postoje različite verzije njenog života" + "Mora spasiti univerzum od velike prijetnje",
                R.drawable.everything_poster,
                createActors("Michelle Yeoh", "Ke Huy Quan", "Stephanie Hsu", "Jamie Lee", "James Hong")

        ));

        movies.add(new Movie(
                "The Batman", "Crime", 7.8, "Batman istražuje niz misterioznih zločina u Gotham Cityju." + "Tokom istrage otkriva korupciju koja pogađa cijeli grad",
                R.drawable.batman_poster,
                createActors("Robert Pattinson", "Zoe Kravitz", "Paul Dano", "Jeffrey Wright", "Andy Serkis")

        ));

        movies.add(new Movie(
                "John Wick: Chapter 4", "Action / Thriller", 7.6, "John Wick pokušava pronaći način da se oslobodi moćne organizacije." + "Na svom putu suočava se sa brojnim protivnicima",
                R.drawable.johnwick_poster,
                createActors("Keanu Reeves", "Donnie Yen", "Bill Skarsgard", "Laurece Fishburne", "Ian McShane")

        ));

        movies.add(new Movie(
                "Guardians of the Galaxy Vol. 3", "Sci-Fi/Action", 7.9, "Čuvari galaksije kreću u opasnu misiju kako bi spasili jednog od svojih" + "Njihovo prijateljstvo ponovno će biti stavljeno na test",
                R.drawable.guardians_poster,
                createActors("Chriss Pratt", "Zoe Saldana", "Dave Bautista", "Karen Gillan", "Bradley Cooper")

        ));

        movies.add(new Movie(
                "Deadpool & Wolverine", "Action / Comedy", 7.5, "Deadpool se udružuje s Wolverinom u neobičnoj avanuri." + "Zajedno se suočavaju s prijetnjom koja može promijeniti njihove svjetove.",
                R.drawable.deadpool_poster,
                createActors("Ryan Reynolds", "Hugh Jackman", "Emma Corrin", "Morena Baccarin", "Rob Delaney")

        ));

        movies.add(new Movie(
                "Inside out 2", "Animation / Family", 7.5, "Riley ulazi u tinejdžerske godine i upoznaje nove emocije" + "Radost i ostale emocije moraju naučiti kako zajedno funkcionisati",
                R.drawable.insideout_poster,
                createActors("Amy Poehler", "Maya Hawke", "Kensington Tallman", "Liza Lapira", "Phyllis Smith")

        ));

        movies.add(new Movie(
                "The Super Mario Bros. Movie", "Animation / Adventure", 7.0, "Mario i Luigi doospijevaju u čudesni svijet" + "Mario kreće u avanturu kako bi spasio svog brata.",
                R.drawable.mario_poster,
                createActors("Chris Pratt", "Anya Taylor-Joy", "Keegan-Michael Key", "Charlie Day", "Jack Black")

        ));

        movies.add(new Movie(
                "Wonka", "Fantasy / Family", 6.9, "Mladi Willy Wonka sanja o otvaranju vlastite prodavnice čokolade" + "Na svom putu upoznaje prijatelje i brojne prepreke.",
                R.drawable.wonka_poster,
                createActors("Timothee Chalamet", "Hugh Grant", "Olivia Colman", "Keegan Michael Key", "Calah Lane")

        ));

        movies.add(new Movie(
                "A Quiet Place: Day One", "Horror / Thriller", 6.3, "Tokom invazije , stanovnici New Yorka bore se za opstanak" + "Tišina postaje njihova jedina šansa za preživljavanje.",
                R.drawable.quietplace_poster,
                createActors("Lupita Nyong'o", "Joseph Quinn", "Alex Wolff", "Djimon Hounsou", "Eliane Umuhire")

        ));

        movies.add(new Movie(
                "Mission:Impossible - Dead Reckoning", "Action/Adventure", 7.6, "Ethan Hunt kreće u potragu za opasnim oružjem" + "Njegova misija postaje utrka protiv vremena",
                R.drawable.missionimpossible_poster,
                createActors("Tom Cruise", "Hayley Atwell", "Ving Rhames", "Simon Pegg", "Rebecca Ferguson")

        ));

        movies.add(new Movie(
                "Killers of the Flower Moon", "Crime / Drama", 7.6, "Film prikazuje zločine nad pripadnicima naroda Osage u Oklahomi" + "Istraga otkriva pohlepu i korupciju",
                R.drawable.killers_poster,
                createActors("Leonardo DiCaprio", "Robert De Niro", "Lily Gladstone", "Jesse Plemons", "Brendan Fraser")

        ));

        movies.add(new Movie(
                "The Hunger Games: The Ballad of Songbirds & Snakes", "Action / Sci-Fi", 6.7, "Film prati mladog Coriolanusa Snowa tokom desetih Igara gladi" + "Njegova uloga mentora mijenja njegov pogled na svijet.",
                R.drawable.hungergames_poster,
                createActors("Tom Blyth", "Rachel Zegler", "Viola Davis", "Peter Dinklage", "Hunter Schafer")

        ));

        movies.add(new Movie(
                "Godzilla Minus One", "Action / Sci-Fi", 7.7, "Japan se nakon rata suočava s pojavom ogromnog čudovišta" + "Preživjeli pokušvaju pronaći način sa odbrane",
                R.drawable.godzilla_poster,
                createActors("Ryunosuke Kamiki", "Minami Hamabe", "Yuki Yamada", "Munetaka Aoki", "Hidetaka Yoshioka")

        ));

        movies.add(new Movie(
                "The Fall Guy", "Action / Comedy", 6.8, "Kaskader se vraća poslu i pokušava naći nestalu filmsku zvijezdu" + "Ubrzo se pronađe sured neobične avanture.",
                R.drawable.fallguy_poster,
                createActors("Ryan Gosling", "Emily Blunt", "Aaron Taylor-Johnson", "Hannah Waddingham", "Winston Duke")

        ));

        return movies;


    }


}
