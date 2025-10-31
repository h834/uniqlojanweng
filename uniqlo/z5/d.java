package z5;

import b6.n;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FontCharacter.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final List<n> f38060a;

    /* renamed from: b, reason: collision with root package name */
    public final char f38061b;

    /* renamed from: c, reason: collision with root package name */
    public final double f38062c;

    /* renamed from: d, reason: collision with root package name */
    public final String f38063d;

    /* renamed from: e, reason: collision with root package name */
    public final String f38064e;

    public d(ArrayList arrayList, char c10, double d5, String str, String str2) {
        this.f38060a = arrayList;
        this.f38061b = c10;
        this.f38062c = d5;
        this.f38063d = str;
        this.f38064e = str2;
    }

    public static int a(char c10, String str, String str2) {
        return str2.hashCode() + a0.a.d(str, (c10 + 0) * 31, 31);
    }

    public final int hashCode() {
        return a(this.f38061b, this.f38064e, this.f38063d);
    }
}
