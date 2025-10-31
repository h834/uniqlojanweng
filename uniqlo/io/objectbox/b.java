package io.objectbox;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: BoxStoreBuilder.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f17328a;

    /* renamed from: b, reason: collision with root package name */
    public File f17329b;

    /* renamed from: c, reason: collision with root package name */
    public String f17330c;

    /* renamed from: d, reason: collision with root package name */
    public Object f17331d;

    /* renamed from: e, reason: collision with root package name */
    public int f17332e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f17333f = new ArrayList();

    public b(byte[] bArr) {
        this.f17328a = Arrays.copyOf(bArr, bArr.length);
    }

    public final void a(c<?> cVar) {
        this.f17333f.add(cVar);
    }
}
