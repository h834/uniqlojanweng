package y8;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StoreSelectionLocal.kt */
/* loaded from: classes.dex */
public final class c implements Parcelable {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;

    @NotNull
    public static final Parcelable.Creator<c> CREATOR;
    public static final c O2O = new c("O2O", 0, "store_id_key_6", "store_name_key", "store_selection_type_key", "last_updated_time_key");
    public static final c PERSONALIZED_STORE = new c("PERSONALIZED_STORE", 1, "store_id_key_6_personalized_store", "store_name_key_personalized_store", "store_selection_type_key_personalized_store", "last_updated_time_key_personalized_store");

    @NotNull
    private final String keyLastUpdatedTime;

    @NotNull
    private final String keyStoreId6;

    @NotNull
    private final String keyStoreName;

    @NotNull
    private final String keyStoreSelectionType;

    private static final /* synthetic */ c[] $values() {
        return new c[]{O2O, PERSONALIZED_STORE};
    }

    static {
        c[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        CREATOR = new Parcelable.Creator<c>() { // from class: y8.c.a
            @Override // android.os.Parcelable.Creator
            public final c createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return c.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final c[] newArray(int i10) {
                return new c[i10];
            }
        };
    }

    private c(String str, int i10, String str2, String str3, String str4, String str5) {
        this.keyStoreId6 = str2;
        this.keyStoreName = str3;
        this.keyStoreSelectionType = str4;
        this.keyLastUpdatedTime = str5;
    }

    @NotNull
    public static fs.a<c> getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public final String getKeyLastUpdatedTime() {
        return this.keyLastUpdatedTime;
    }

    @NotNull
    public final String getKeyStoreId6() {
        return this.keyStoreId6;
    }

    @NotNull
    public final String getKeyStoreName() {
        return this.keyStoreName;
    }

    @NotNull
    public final String getKeyStoreSelectionType() {
        return this.keyStoreSelectionType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(name());
    }
}
