package m3;

import androidx.media3.common.m;

/* compiled from: Id3Frame.java */
/* loaded from: classes.dex */
public abstract class h implements m.b {

    /* renamed from: a, reason: collision with root package name */
    public final String f23089a;

    public h(String str) {
        this.f23089a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f23089a;
    }
}
