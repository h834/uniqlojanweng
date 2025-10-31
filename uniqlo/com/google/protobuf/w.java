package com.google.protobuf;

import com.facebook.stetho.common.Utf8Charset;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: Internal.java */
/* loaded from: classes2.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f10490a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f10491b;

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface a {
        int getNumber();
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface b<T extends a> {
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface c {
        boolean a(int i10);
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface d extends e<Integer> {
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface e<E> extends List<E>, RandomAccess {
        void b();

        e<E> c(int i10);

        boolean g();
    }

    static {
        Charset.forName("US-ASCII");
        f10490a = Charset.forName(Utf8Charset.NAME);
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f10491b = bArr;
        ByteBuffer.wrap(bArr);
        h.d(bArr, 0, 0, false);
    }

    public static int a(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }
}
