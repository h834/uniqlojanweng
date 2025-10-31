package com.google.protobuf;

import com.google.protobuf.g;

/* compiled from: ByteString.java */
/* loaded from: classes2.dex */
public final class f extends g.a {

    /* renamed from: a, reason: collision with root package name */
    public int f10350a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final int f10351b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f10352c;

    public f(g gVar) {
        this.f10352c = gVar;
        this.f10351b = gVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f10350a < this.f10351b) {
            return true;
        }
        return false;
    }
}
