package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
@Deprecated
/* loaded from: classes.dex */
public final class ChannelIdValue extends gb.a {

    @NonNull
    public static final Parcelable.Creator<ChannelIdValue> CREATOR = new ub.b();

    /* renamed from: a, reason: collision with root package name */
    public final a f8853a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8854b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8855c;

    /* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    /* loaded from: classes.dex */
    public static class UnsupportedChannelIdValueTypeException extends Exception {
        public UnsupportedChannelIdValueTypeException(int i10) {
            super(String.format("ChannelIdValueType %s not supported", Integer.valueOf(i10)));
        }
    }

    /* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    /* loaded from: classes.dex */
    public enum a implements Parcelable {
        ABSENT(0),
        STRING(1),
        OBJECT(2);


        @NonNull
        public static final Parcelable.Creator<a> CREATOR = new c();
        private final int zzb;

        a(int i10) {
            this.zzb = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeInt(this.zzb);
        }
    }

    static {
        new ChannelIdValue();
        new ChannelIdValue("unavailable");
        new ChannelIdValue("unused");
    }

    public ChannelIdValue() {
        this.f8853a = a.ABSENT;
        this.f8855c = null;
        this.f8854b = null;
    }

    public final boolean equals(@NonNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelIdValue)) {
            return false;
        }
        ChannelIdValue channelIdValue = (ChannelIdValue) obj;
        a aVar = channelIdValue.f8853a;
        a aVar2 = this.f8853a;
        if (!aVar2.equals(aVar)) {
            return false;
        }
        int ordinal = aVar2.ordinal();
        if (ordinal == 0) {
            return true;
        }
        if (ordinal != 1) {
            if (ordinal != 2) {
                return false;
            }
            return this.f8855c.equals(channelIdValue.f8855c);
        }
        return this.f8854b.equals(channelIdValue.f8854b);
    }

    public final int hashCode() {
        a aVar = this.f8853a;
        int hashCode = aVar.hashCode() + 31;
        int ordinal = aVar.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                return hashCode;
            }
            return this.f8855c.hashCode() + (hashCode * 31);
        }
        return this.f8854b.hashCode() + (hashCode * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 2, this.f8853a.zzb);
        gb.b.m(parcel, 3, this.f8854b, false);
        gb.b.m(parcel, 4, this.f8855c, false);
        gb.b.s(r10, parcel);
    }

    public ChannelIdValue(int i10, String str, String str2) {
        try {
            for (a aVar : a.values()) {
                if (i10 == aVar.zzb) {
                    this.f8853a = aVar;
                    this.f8854b = str;
                    this.f8855c = str2;
                    return;
                }
            }
            throw new UnsupportedChannelIdValueTypeException(i10);
        } catch (UnsupportedChannelIdValueTypeException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public ChannelIdValue(String str) {
        this.f8854b = str;
        this.f8853a = a.STRING;
        this.f8855c = null;
    }
}
