package a2;

import java.util.HashSet;

/* compiled from: MediaLibraryInfo.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet<String> f154a = new HashSet<>();

    /* renamed from: b, reason: collision with root package name */
    public static String f155b = "media3.common";

    public static synchronized void a(String str) {
        synchronized (l.class) {
            if (f154a.add(str)) {
                f155b += ", " + str;
            }
        }
    }
}
