package androidx.media3.ui;

import androidx.media3.ui.c;

/* compiled from: TimeBar.java */
/* loaded from: classes.dex */
public interface e {

    /* compiled from: TimeBar.java */
    /* loaded from: classes.dex */
    public interface a {
        void G(long j10);

        void N(long j10);

        void Q(long j10, boolean z10);
    }

    void a(long[] jArr, boolean[] zArr, int i10);

    void b(c.b bVar);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j10);

    void setDuration(long j10);

    void setEnabled(boolean z10);

    void setPosition(long j10);
}
