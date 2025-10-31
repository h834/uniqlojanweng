package sl;

import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.m;
import zr.o;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PermissionType.kt */
/* loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a LOCATION_GPS_OFF;
    private final int confirmText;
    private final int image;
    private final int message;

    @NotNull
    private final List<String> permission;
    private final int rejectText;
    public static final a CAMERA_BARCODE_READER = new a("CAMERA_BARCODE_READER", 0, R.drawable.illust_scantag, R.string.text_product_scan_instruction02, R.string.text_allow_camera_access, R.string.text_no, o.b("android.permission.CAMERA"));
    public static final a LOCATION_STORE_LIST = new a("LOCATION_STORE_LIST", 1, R.drawable.ic_illust_gps, R.string.text_gps_instruction01, R.string.text_gps_permission, R.string.text_dont_allow, o.b("android.permission.ACCESS_COARSE_LOCATION"));
    public static final a LOCATION_STORE_DETAIL = new a("LOCATION_STORE_DETAIL", 2, R.drawable.ic_illust_gps, R.string.text_gps_instruction02, R.string.text_gps_permission, R.string.text_dont_allow, o.b("android.permission.ACCESS_COARSE_LOCATION"));
    public static final a LOCATION_FAVORITE_LIST = new a("LOCATION_FAVORITE_LIST", 3, R.drawable.ic_illust_gps, R.string.text_gps_instruction01, R.string.text_gps_permission, R.string.text_dont_allow, o.b("android.permission.ACCESS_COARSE_LOCATION"));
    public static final a LOCATION_PRODUCT = new a("LOCATION_PRODUCT", 4, R.drawable.ic_illust_gps, R.string.text_gps_instruction02, R.string.text_gps_permission, R.string.text_dont_allow, o.b("android.permission.ACCESS_COARSE_LOCATION"));
    public static final a LOCATION_DENIED = new a("LOCATION_DENIED", 5, R.drawable.ic_illust_gps, R.string.text_gps_setting_alert, R.string.text_ok, R.string.text_cancel, o.b("android.permission.ACCESS_COARSE_LOCATION"));

    private static final /* synthetic */ a[] $values() {
        return new a[]{CAMERA_BARCODE_READER, LOCATION_STORE_LIST, LOCATION_STORE_DETAIL, LOCATION_FAVORITE_LIST, LOCATION_PRODUCT, LOCATION_DENIED, LOCATION_GPS_OFF};
    }

    static {
        String[] elements = new String[0];
        Intrinsics.checkNotNullParameter(elements, "elements");
        LOCATION_GPS_OFF = new a("LOCATION_GPS_OFF", 6, R.drawable.ic_illust_gps, R.string.text_gps_setting_alert, R.string.text_ok, R.string.text_cancel, m.h(elements));
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private a(String str, int i10, int i11, int i12, int i13, int i14, List list) {
        this.image = i11;
        this.message = i12;
        this.confirmText = i13;
        this.rejectText = i14;
        this.permission = list;
    }

    @NotNull
    public static fs.a<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int getConfirmText() {
        return this.confirmText;
    }

    public final int getImage() {
        return this.image;
    }

    public final int getMessage() {
        return this.message;
    }

    @NotNull
    public final List<String> getPermission() {
        return this.permission;
    }

    public final int getRejectText() {
        return this.rejectText;
    }
}
