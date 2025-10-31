package androidx.media3.datasource;

import a2.h;
import android.net.Uri;
import e2.d;
import e2.i;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: DataSource.java */
/* loaded from: classes.dex */
public interface a extends h {

    /* compiled from: DataSource.java */
    /* renamed from: androidx.media3.datasource.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0040a {
        a a();
    }

    long a(d dVar);

    default Map<String, List<String>> b() {
        return Collections.emptyMap();
    }

    void close();

    Uri getUri();

    void m(i iVar);
}
