package dn;

import a2.p;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoPlayerData.kt */
/* loaded from: classes2.dex */
public final class h implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public int f12153a;

    /* renamed from: b, reason: collision with root package name */
    public long f12154b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12155c;

    public h() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f12153a == hVar.f12153a && this.f12154b == hVar.f12154b && this.f12155c == hVar.f12155c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f12155c) + p.b(this.f12154b, Integer.hashCode(this.f12153a) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "VideoPlayerData(playbackWindowIndex=" + this.f12153a + ", playbackPosition=" + this.f12154b + ", isEnded=" + this.f12155c + ")";
    }

    public h(int i10) {
        this.f12153a = 0;
        this.f12154b = 0L;
        this.f12155c = false;
    }
}
