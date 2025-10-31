package ar;

import yq.c;

/* compiled from: ObjectHelper.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f6240a = new a();

    /* compiled from: ObjectHelper.java */
    /* loaded from: classes2.dex */
    public static final class a implements c<Object, Object> {
    }

    public static void a(int i10, String str) {
        if (i10 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i10);
    }
}
