package s3;

import ag.x;
import d2.q;
import xd.t;

/* compiled from: MetadataUtil.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f30358a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    public static m3.e a(int i10, q qVar) {
        int f10 = qVar.f();
        if (qVar.f() == 1684108385) {
            qVar.H(8);
            String q10 = qVar.q(f10 - 16);
            return new m3.e("und", q10, q10);
        }
        d2.k.f("MetadataUtil", "Failed to parse comment attribute: " + a.a(i10));
        return null;
    }

    public static m3.a b(q qVar) {
        String str;
        int f10 = qVar.f();
        if (qVar.f() == 1684108385) {
            int f11 = qVar.f() & 16777215;
            if (f11 == 13) {
                str = "image/jpeg";
            } else if (f11 == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                androidx.activity.b.n("Unrecognized cover art flags: ", f11, "MetadataUtil");
                return null;
            }
            qVar.H(4);
            int i10 = f10 - 16;
            byte[] bArr = new byte[i10];
            qVar.d(bArr, 0, i10);
            return new m3.a(3, str, null, bArr);
        }
        d2.k.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static m3.l c(int i10, q qVar, String str) {
        int f10 = qVar.f();
        if (qVar.f() == 1684108385 && f10 >= 22) {
            qVar.H(10);
            int A = qVar.A();
            if (A > 0) {
                String f11 = x.f("", A);
                int A2 = qVar.A();
                if (A2 > 0) {
                    f11 = f11 + "/" + A2;
                }
                return new m3.l(str, null, t.w(f11));
            }
        }
        d2.k.f("MetadataUtil", "Failed to parse index/count attribute: " + a.a(i10));
        return null;
    }

    public static m3.l d(int i10, q qVar, String str) {
        int f10 = qVar.f();
        if (qVar.f() == 1684108385) {
            qVar.H(8);
            return new m3.l(str, null, t.w(qVar.q(f10 - 16)));
        }
        d2.k.f("MetadataUtil", "Failed to parse text attribute: " + a.a(i10));
        return null;
    }

    public static m3.h e(int i10, String str, q qVar, boolean z10, boolean z11) {
        int f10 = f(qVar);
        if (z11) {
            f10 = Math.min(1, f10);
        }
        if (f10 >= 0) {
            if (z10) {
                return new m3.l(str, null, t.w(Integer.toString(f10)));
            }
            return new m3.e("und", str, Integer.toString(f10));
        }
        d2.k.f("MetadataUtil", "Failed to parse uint8 attribute: " + a.a(i10));
        return null;
    }

    public static int f(q qVar) {
        qVar.H(4);
        if (qVar.f() == 1684108385) {
            qVar.H(8);
            return qVar.v();
        }
        d2.k.f("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
