package xe;

import java.io.File;
import java.io.FilenameFilter;

/* compiled from: CrashlyticsAppQualitySessionsStore.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final h f35582d = new FilenameFilter() { // from class: xe.h
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("aqs.");
        }
    };

    /* renamed from: e, reason: collision with root package name */
    public static final w2.b f35583e = new w2.b(4);

    /* renamed from: a, reason: collision with root package name */
    public final df.d f35584a;

    /* renamed from: b, reason: collision with root package name */
    public String f35585b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f35586c = null;

    public i(df.d dVar) {
        this.f35584a = dVar;
    }
}
