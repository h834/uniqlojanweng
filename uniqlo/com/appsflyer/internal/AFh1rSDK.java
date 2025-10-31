package com.appsflyer.internal;

/* loaded from: classes.dex */
public abstract class AFh1rSDK extends AFa1pSDK {

    /* renamed from: i, reason: collision with root package name */
    private final boolean f7799i;

    /* renamed from: w, reason: collision with root package name */
    private final boolean f7800w;

    public AFh1rSDK() {
        this(null, null, null);
    }

    public AFh1rSDK(String str, Boolean bool, Boolean bool2) {
        super(str, null, Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false));
        this.f7799i = bool != null ? bool.booleanValue() : true;
        this.f7800w = true;
    }
}
