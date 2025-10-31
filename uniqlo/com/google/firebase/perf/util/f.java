package com.google.firebase.perf.util;

import java.util.NoSuchElementException;

/* compiled from: Optional.java */
/* loaded from: classes2.dex */
public final class f<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T f10109a;

    public f() {
        this.f10109a = null;
    }

    public final T a() {
        T t7 = this.f10109a;
        if (t7 != null) {
            return t7;
        }
        throw new NoSuchElementException("No value present");
    }

    public final boolean b() {
        if (this.f10109a != null) {
            return true;
        }
        return false;
    }

    public f(T t7) {
        if (t7 != null) {
            this.f10109a = t7;
            return;
        }
        throw new NullPointerException("value for optional is empty.");
    }
}
