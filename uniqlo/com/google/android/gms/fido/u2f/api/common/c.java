package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.u2f.api.common.ChannelIdValue;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int readInt = parcel.readInt();
        try {
            Parcelable.Creator<ChannelIdValue> creator = ChannelIdValue.CREATOR;
            for (ChannelIdValue.a aVar : ChannelIdValue.a.values()) {
                if (readInt == aVar.zzb) {
                    return aVar;
                }
            }
            throw new ChannelIdValue.UnsupportedChannelIdValueTypeException(readInt);
        } catch (ChannelIdValue.UnsupportedChannelIdValueTypeException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ChannelIdValue.a[i10];
    }
}
