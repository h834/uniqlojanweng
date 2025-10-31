package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h;

/* compiled from: ByteString.java */
/* loaded from: classes.dex */
public final class g extends h.a {

    /* renamed from: a, reason: collision with root package name */
    public int f3105a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final int f3106b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f3107c;

    public g(h hVar) {
        this.f3107c = hVar;
        this.f3106b = hVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f3105a < this.f3106b) {
            return true;
        }
        return false;
    }
}
