package com.fastretailing.uqpay;

import a0.f;
import a2.p;
import android.util.SparseIntArray;
import android.view.View;
import com.uniqlo.sg.catalogue.R;
import h1.e;
import h1.v;
import i9.b;
import i9.b0;
import i9.b1;
import i9.b2;
import i9.b3;
import i9.d;
import i9.d0;
import i9.d1;
import i9.d2;
import i9.d3;
import i9.f0;
import i9.f1;
import i9.f2;
import i9.f3;
import i9.h;
import i9.h0;
import i9.h1;
import i9.h2;
import i9.j;
import i9.j0;
import i9.j1;
import i9.j2;
import i9.l;
import i9.l0;
import i9.l1;
import i9.l2;
import i9.n;
import i9.n0;
import i9.n1;
import i9.n2;
import i9.p0;
import i9.p1;
import i9.p2;
import i9.r;
import i9.r0;
import i9.r1;
import i9.r2;
import i9.t;
import i9.t0;
import i9.t1;
import i9.t2;
import i9.v0;
import i9.v1;
import i9.v2;
import i9.x;
import i9.x0;
import i9.x1;
import i9.x2;
import i9.z;
import i9.z0;
import i9.z1;
import i9.z2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class DataBinderMapperImpl extends e {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f8278a;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final HashMap<String, Integer> f8279a;

        static {
            HashMap<String, Integer> hashMap = new HashMap<>(55);
            f8279a = hashMap;
            f.p(R.layout.lib_payment_activity_bank_registration, hashMap, "layout/lib_payment_activity_bank_registration_0", R.layout.lib_payment_activity_card_list, "layout/lib_payment_activity_card_list_0", R.layout.lib_payment_activity_card_registration, "layout/lib_payment_activity_card_registration_0", R.layout.lib_payment_activity_dpay_registration, "layout/lib_payment_activity_dpay_registration_0");
            f.p(R.layout.lib_payment_activity_onboarding, hashMap, "layout/lib_payment_activity_onboarding_0", R.layout.lib_payment_barcode_dialog, "layout/lib_payment_barcode_dialog_0", R.layout.lib_payment_barcode_view, "layout/lib_payment_barcode_view_0", R.layout.lib_payment_button_add_payment_method, "layout/lib_payment_button_add_payment_method_0");
            f.p(R.layout.lib_payment_cell_bank_list, hashMap, "layout/lib_payment_cell_bank_list_0", R.layout.lib_payment_cell_bank_selection, "layout/lib_payment_cell_bank_selection_0", R.layout.lib_payment_cell_bank_selection_no_hit, "layout/lib_payment_cell_bank_selection_no_hit_0", R.layout.lib_payment_cell_bank_selection_separator, "layout/lib_payment_cell_bank_selection_separator_0");
            f.p(R.layout.lib_payment_cell_bank_selection_shadow, hashMap, "layout/lib_payment_cell_bank_selection_shadow_0", R.layout.lib_payment_cell_card_list, "layout/lib_payment_cell_card_list_0", R.layout.lib_payment_cell_card_list_error, "layout/lib_payment_cell_card_list_error_0", R.layout.lib_payment_cell_card_list_item_margin, "layout/lib_payment_cell_card_list_item_margin_0");
            f.p(R.layout.lib_payment_cell_card_list_placeholder, hashMap, "layout/lib_payment_cell_card_list_placeholder_0", R.layout.lib_payment_cell_card_option, "layout/lib_payment_cell_card_option_0", R.layout.lib_payment_cell_card_setting, "layout/lib_payment_cell_card_setting_0", R.layout.lib_payment_cell_dpay_list, "layout/lib_payment_cell_dpay_list_0");
            f.p(R.layout.lib_payment_cell_new_card, hashMap, "layout/lib_payment_cell_new_card_0", R.layout.lib_payment_cell_sms_auth, "layout/lib_payment_cell_sms_auth_0", R.layout.lib_payment_cell_usage_limit, "layout/lib_payment_cell_usage_limit_0", R.layout.lib_payment_dialog_card_menu, "layout/lib_payment_dialog_card_menu_0");
            f.p(R.layout.lib_payment_dialog_card_option, hashMap, "layout/lib_payment_dialog_card_option_0", R.layout.lib_payment_dialog_card_register, "layout/lib_payment_dialog_card_register_0", R.layout.lib_payment_dialog_coupon_received, "layout/lib_payment_dialog_coupon_received_0", R.layout.lib_payment_dialog_payment_complete, "layout/lib_payment_dialog_payment_complete_0");
            f.p(R.layout.lib_payment_fragment_bank_agreement, hashMap, "layout/lib_payment_fragment_bank_agreement_0", R.layout.lib_payment_fragment_bank_input_form, "layout/lib_payment_fragment_bank_input_form_0", R.layout.lib_payment_fragment_bank_selection, "layout/lib_payment_fragment_bank_selection_0", R.layout.lib_payment_fragment_card_cvv_description, "layout/lib_payment_fragment_card_cvv_description_0");
            f.p(R.layout.lib_payment_fragment_card_deactivate, hashMap, "layout/lib_payment_fragment_card_deactivate_0", R.layout.lib_payment_fragment_card_list, "layout/lib_payment_fragment_card_list_0", R.layout.lib_payment_fragment_card_registration, "layout/lib_payment_fragment_card_registration_0", R.layout.lib_payment_fragment_card_setting, "layout/lib_payment_fragment_card_setting_0");
            f.p(R.layout.lib_payment_fragment_card_tab, hashMap, "layout/lib_payment_fragment_card_tab_0", R.layout.lib_payment_fragment_dpay_registration_web, "layout/lib_payment_fragment_dpay_registration_web_0", R.layout.lib_payment_fragment_onboarding, "layout/lib_payment_fragment_onboarding_0", R.layout.lib_payment_fragment_onboarding_content, "layout/lib_payment_fragment_onboarding_content_0");
            f.p(R.layout.lib_payment_fragment_pay_web, hashMap, "layout/lib_payment_fragment_pay_web_0", R.layout.lib_payment_fragment_paycard, "layout/lib_payment_fragment_paycard_0", R.layout.lib_payment_fragment_sms_authentication, "layout/lib_payment_fragment_sms_authentication_0", R.layout.lib_payment_fragment_sms_code, "layout/lib_payment_fragment_sms_code_0");
            f.p(R.layout.lib_payment_fragment_sms_send, hashMap, "layout/lib_payment_fragment_sms_send_0", R.layout.lib_payment_loading, "layout/lib_payment_loading_0", R.layout.lib_payment_lock, "layout/lib_payment_lock_0", R.layout.lib_payment_qr_view, "layout/lib_payment_qr_view_0");
            f.p(R.layout.lib_payment_tutorial_instruction_overlay, hashMap, "layout/lib_payment_tutorial_instruction_overlay_0", R.layout.lib_payment_view_card_list_loading, "layout/lib_payment_view_card_list_loading_0", R.layout.lib_payment_view_card_list_tab, "layout/lib_payment_view_card_list_tab_0", R.layout.lib_payment_view_membership_card, "layout/lib_payment_view_membership_card_0");
            hashMap.put("layout/lib_payment_view_paycard_0", Integer.valueOf(R.layout.lib_payment_view_paycard));
            hashMap.put("layout/lib_payment_view_progressbar_0", Integer.valueOf(R.layout.lib_payment_view_progressbar));
            hashMap.put("layout/lib_view_progressbar_0", Integer.valueOf(R.layout.lib_view_progressbar));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(55);
        f8278a = sparseIntArray;
        sparseIntArray.put(R.layout.lib_payment_activity_bank_registration, 1);
        sparseIntArray.put(R.layout.lib_payment_activity_card_list, 2);
        sparseIntArray.put(R.layout.lib_payment_activity_card_registration, 3);
        sparseIntArray.put(R.layout.lib_payment_activity_dpay_registration, 4);
        sparseIntArray.put(R.layout.lib_payment_activity_onboarding, 5);
        sparseIntArray.put(R.layout.lib_payment_barcode_dialog, 6);
        sparseIntArray.put(R.layout.lib_payment_barcode_view, 7);
        sparseIntArray.put(R.layout.lib_payment_button_add_payment_method, 8);
        sparseIntArray.put(R.layout.lib_payment_cell_bank_list, 9);
        sparseIntArray.put(R.layout.lib_payment_cell_bank_selection, 10);
        sparseIntArray.put(R.layout.lib_payment_cell_bank_selection_no_hit, 11);
        sparseIntArray.put(R.layout.lib_payment_cell_bank_selection_separator, 12);
        sparseIntArray.put(R.layout.lib_payment_cell_bank_selection_shadow, 13);
        sparseIntArray.put(R.layout.lib_payment_cell_card_list, 14);
        sparseIntArray.put(R.layout.lib_payment_cell_card_list_error, 15);
        sparseIntArray.put(R.layout.lib_payment_cell_card_list_item_margin, 16);
        sparseIntArray.put(R.layout.lib_payment_cell_card_list_placeholder, 17);
        sparseIntArray.put(R.layout.lib_payment_cell_card_option, 18);
        sparseIntArray.put(R.layout.lib_payment_cell_card_setting, 19);
        sparseIntArray.put(R.layout.lib_payment_cell_dpay_list, 20);
        sparseIntArray.put(R.layout.lib_payment_cell_new_card, 21);
        sparseIntArray.put(R.layout.lib_payment_cell_sms_auth, 22);
        sparseIntArray.put(R.layout.lib_payment_cell_usage_limit, 23);
        sparseIntArray.put(R.layout.lib_payment_dialog_card_menu, 24);
        sparseIntArray.put(R.layout.lib_payment_dialog_card_option, 25);
        sparseIntArray.put(R.layout.lib_payment_dialog_card_register, 26);
        sparseIntArray.put(R.layout.lib_payment_dialog_coupon_received, 27);
        sparseIntArray.put(R.layout.lib_payment_dialog_payment_complete, 28);
        sparseIntArray.put(R.layout.lib_payment_fragment_bank_agreement, 29);
        sparseIntArray.put(R.layout.lib_payment_fragment_bank_input_form, 30);
        sparseIntArray.put(R.layout.lib_payment_fragment_bank_selection, 31);
        sparseIntArray.put(R.layout.lib_payment_fragment_card_cvv_description, 32);
        sparseIntArray.put(R.layout.lib_payment_fragment_card_deactivate, 33);
        sparseIntArray.put(R.layout.lib_payment_fragment_card_list, 34);
        sparseIntArray.put(R.layout.lib_payment_fragment_card_registration, 35);
        sparseIntArray.put(R.layout.lib_payment_fragment_card_setting, 36);
        sparseIntArray.put(R.layout.lib_payment_fragment_card_tab, 37);
        sparseIntArray.put(R.layout.lib_payment_fragment_dpay_registration_web, 38);
        sparseIntArray.put(R.layout.lib_payment_fragment_onboarding, 39);
        sparseIntArray.put(R.layout.lib_payment_fragment_onboarding_content, 40);
        sparseIntArray.put(R.layout.lib_payment_fragment_pay_web, 41);
        sparseIntArray.put(R.layout.lib_payment_fragment_paycard, 42);
        sparseIntArray.put(R.layout.lib_payment_fragment_sms_authentication, 43);
        sparseIntArray.put(R.layout.lib_payment_fragment_sms_code, 44);
        sparseIntArray.put(R.layout.lib_payment_fragment_sms_send, 45);
        sparseIntArray.put(R.layout.lib_payment_loading, 46);
        sparseIntArray.put(R.layout.lib_payment_lock, 47);
        sparseIntArray.put(R.layout.lib_payment_qr_view, 48);
        sparseIntArray.put(R.layout.lib_payment_tutorial_instruction_overlay, 49);
        sparseIntArray.put(R.layout.lib_payment_view_card_list_loading, 50);
        sparseIntArray.put(R.layout.lib_payment_view_card_list_tab, 51);
        sparseIntArray.put(R.layout.lib_payment_view_membership_card, 52);
        sparseIntArray.put(R.layout.lib_payment_view_paycard, 53);
        sparseIntArray.put(R.layout.lib_payment_view_progressbar, 54);
        sparseIntArray.put(R.layout.lib_view_progressbar, 55);
    }

    @Override // h1.e
    public final List<e> a() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.fastretailing.design.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // h1.e
    public final v b(h1.f fVar, View view, int i10) {
        int i11 = f8278a.get(i10);
        if (i11 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                int i12 = (i11 - 1) / 50;
                if (i12 != 0) {
                    if (i12 == 1) {
                        switch (i11) {
                            case 51:
                                if ("layout/lib_payment_view_card_list_tab_0".equals(tag)) {
                                    return new x2(view, fVar);
                                }
                                throw new IllegalArgumentException(p.i("The tag for lib_payment_view_card_list_tab is invalid. Received: ", tag));
                            case 52:
                                if ("layout/lib_payment_view_membership_card_0".equals(tag)) {
                                    return new z2(view, fVar);
                                }
                                throw new IllegalArgumentException(p.i("The tag for lib_payment_view_membership_card is invalid. Received: ", tag));
                            case 53:
                                if ("layout/lib_payment_view_paycard_0".equals(tag)) {
                                    return new b3(view, fVar);
                                }
                                throw new IllegalArgumentException(p.i("The tag for lib_payment_view_paycard is invalid. Received: ", tag));
                            case 54:
                                if ("layout/lib_payment_view_progressbar_0".equals(tag)) {
                                    return new d3(view, fVar);
                                }
                                throw new IllegalArgumentException(p.i("The tag for lib_payment_view_progressbar is invalid. Received: ", tag));
                            case 55:
                                if ("layout/lib_view_progressbar_0".equals(tag)) {
                                    return new f3(view, fVar);
                                }
                                throw new IllegalArgumentException(p.i("The tag for lib_view_progressbar is invalid. Received: ", tag));
                            default:
                                return null;
                        }
                    }
                } else {
                    switch (i11) {
                        case 1:
                            if ("layout/lib_payment_activity_bank_registration_0".equals(tag)) {
                                return new b(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_activity_bank_registration is invalid. Received: ", tag));
                        case 2:
                            if ("layout/lib_payment_activity_card_list_0".equals(tag)) {
                                return new d(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_activity_card_list is invalid. Received: ", tag));
                        case 3:
                            if ("layout/lib_payment_activity_card_registration_0".equals(tag)) {
                                return new i9.f(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_activity_card_registration is invalid. Received: ", tag));
                        case 4:
                            if ("layout/lib_payment_activity_dpay_registration_0".equals(tag)) {
                                return new h(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_activity_dpay_registration is invalid. Received: ", tag));
                        case 5:
                            if ("layout/lib_payment_activity_onboarding_0".equals(tag)) {
                                return new j(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_activity_onboarding is invalid. Received: ", tag));
                        case 6:
                            if ("layout/lib_payment_barcode_dialog_0".equals(tag)) {
                                return new l(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_barcode_dialog is invalid. Received: ", tag));
                        case 7:
                            if ("layout/lib_payment_barcode_view_0".equals(tag)) {
                                return new n(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_barcode_view is invalid. Received: ", tag));
                        case 8:
                            if ("layout/lib_payment_button_add_payment_method_0".equals(tag)) {
                                return new i9.p(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_button_add_payment_method is invalid. Received: ", tag));
                        case 9:
                            if ("layout/lib_payment_cell_bank_list_0".equals(tag)) {
                                return new r(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_bank_list is invalid. Received: ", tag));
                        case 10:
                            if ("layout/lib_payment_cell_bank_selection_0".equals(tag)) {
                                return new t(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_bank_selection is invalid. Received: ", tag));
                        case 11:
                            if ("layout/lib_payment_cell_bank_selection_no_hit_0".equals(tag)) {
                                return new i9.v(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_bank_selection_no_hit is invalid. Received: ", tag));
                        case 12:
                            if ("layout/lib_payment_cell_bank_selection_separator_0".equals(tag)) {
                                return new x(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_bank_selection_separator is invalid. Received: ", tag));
                        case 13:
                            if ("layout/lib_payment_cell_bank_selection_shadow_0".equals(tag)) {
                                return new z(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_bank_selection_shadow is invalid. Received: ", tag));
                        case 14:
                            if ("layout/lib_payment_cell_card_list_0".equals(tag)) {
                                return new b0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_card_list is invalid. Received: ", tag));
                        case 15:
                            if ("layout/lib_payment_cell_card_list_error_0".equals(tag)) {
                                return new d0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_card_list_error is invalid. Received: ", tag));
                        case 16:
                            if ("layout/lib_payment_cell_card_list_item_margin_0".equals(tag)) {
                                return new f0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_card_list_item_margin is invalid. Received: ", tag));
                        case 17:
                            if ("layout/lib_payment_cell_card_list_placeholder_0".equals(tag)) {
                                return new h0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_card_list_placeholder is invalid. Received: ", tag));
                        case 18:
                            if ("layout/lib_payment_cell_card_option_0".equals(tag)) {
                                return new j0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_card_option is invalid. Received: ", tag));
                        case 19:
                            if ("layout/lib_payment_cell_card_setting_0".equals(tag)) {
                                return new l0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_card_setting is invalid. Received: ", tag));
                        case 20:
                            if ("layout/lib_payment_cell_dpay_list_0".equals(tag)) {
                                return new n0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_dpay_list is invalid. Received: ", tag));
                        case 21:
                            if ("layout/lib_payment_cell_new_card_0".equals(tag)) {
                                return new p0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_new_card is invalid. Received: ", tag));
                        case 22:
                            if ("layout/lib_payment_cell_sms_auth_0".equals(tag)) {
                                return new r0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_sms_auth is invalid. Received: ", tag));
                        case 23:
                            if ("layout/lib_payment_cell_usage_limit_0".equals(tag)) {
                                return new t0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_cell_usage_limit is invalid. Received: ", tag));
                        case 24:
                            if ("layout/lib_payment_dialog_card_menu_0".equals(tag)) {
                                return new v0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_dialog_card_menu is invalid. Received: ", tag));
                        case 25:
                            if ("layout/lib_payment_dialog_card_option_0".equals(tag)) {
                                return new x0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_dialog_card_option is invalid. Received: ", tag));
                        case 26:
                            if ("layout/lib_payment_dialog_card_register_0".equals(tag)) {
                                return new z0(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_dialog_card_register is invalid. Received: ", tag));
                        case 27:
                            if ("layout/lib_payment_dialog_coupon_received_0".equals(tag)) {
                                return new b1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_dialog_coupon_received is invalid. Received: ", tag));
                        case 28:
                            if ("layout/lib_payment_dialog_payment_complete_0".equals(tag)) {
                                return new d1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_dialog_payment_complete is invalid. Received: ", tag));
                        case 29:
                            if ("layout/lib_payment_fragment_bank_agreement_0".equals(tag)) {
                                return new f1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_bank_agreement is invalid. Received: ", tag));
                        case 30:
                            if ("layout/lib_payment_fragment_bank_input_form_0".equals(tag)) {
                                return new h1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_bank_input_form is invalid. Received: ", tag));
                        case 31:
                            if ("layout/lib_payment_fragment_bank_selection_0".equals(tag)) {
                                return new j1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_bank_selection is invalid. Received: ", tag));
                        case 32:
                            if ("layout/lib_payment_fragment_card_cvv_description_0".equals(tag)) {
                                return new l1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_card_cvv_description is invalid. Received: ", tag));
                        case 33:
                            if ("layout/lib_payment_fragment_card_deactivate_0".equals(tag)) {
                                return new n1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_card_deactivate is invalid. Received: ", tag));
                        case 34:
                            if ("layout/lib_payment_fragment_card_list_0".equals(tag)) {
                                return new p1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_card_list is invalid. Received: ", tag));
                        case 35:
                            if ("layout/lib_payment_fragment_card_registration_0".equals(tag)) {
                                return new r1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_card_registration is invalid. Received: ", tag));
                        case 36:
                            if ("layout/lib_payment_fragment_card_setting_0".equals(tag)) {
                                return new t1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_card_setting is invalid. Received: ", tag));
                        case 37:
                            if ("layout/lib_payment_fragment_card_tab_0".equals(tag)) {
                                return new v1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_card_tab is invalid. Received: ", tag));
                        case 38:
                            if ("layout/lib_payment_fragment_dpay_registration_web_0".equals(tag)) {
                                return new x1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_dpay_registration_web is invalid. Received: ", tag));
                        case 39:
                            if ("layout/lib_payment_fragment_onboarding_0".equals(tag)) {
                                return new z1(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_onboarding is invalid. Received: ", tag));
                        case 40:
                            if ("layout/lib_payment_fragment_onboarding_content_0".equals(tag)) {
                                return new b2(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_onboarding_content is invalid. Received: ", tag));
                        case 41:
                            if ("layout/lib_payment_fragment_pay_web_0".equals(tag)) {
                                return new d2(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_pay_web is invalid. Received: ", tag));
                        case 42:
                            if ("layout/lib_payment_fragment_paycard_0".equals(tag)) {
                                return new f2(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_paycard is invalid. Received: ", tag));
                        case 43:
                            if ("layout/lib_payment_fragment_sms_authentication_0".equals(tag)) {
                                return new h2(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_sms_authentication is invalid. Received: ", tag));
                        case 44:
                            if ("layout/lib_payment_fragment_sms_code_0".equals(tag)) {
                                return new j2(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_sms_code is invalid. Received: ", tag));
                        case 45:
                            if ("layout/lib_payment_fragment_sms_send_0".equals(tag)) {
                                return new l2(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_fragment_sms_send is invalid. Received: ", tag));
                        case 46:
                            if ("layout/lib_payment_loading_0".equals(tag)) {
                                return new n2(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_loading is invalid. Received: ", tag));
                        case 47:
                            if ("layout/lib_payment_lock_0".equals(tag)) {
                                return new p2(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_lock is invalid. Received: ", tag));
                        case 48:
                            if ("layout/lib_payment_qr_view_0".equals(tag)) {
                                return new r2(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_qr_view is invalid. Received: ", tag));
                        case 49:
                            if ("layout/lib_payment_tutorial_instruction_overlay_0".equals(tag)) {
                                return new t2(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_tutorial_instruction_overlay is invalid. Received: ", tag));
                        case 50:
                            if ("layout/lib_payment_view_card_list_loading_0".equals(tag)) {
                                return new v2(view, fVar);
                            }
                            throw new IllegalArgumentException(p.i("The tag for lib_payment_view_card_list_loading is invalid. Received: ", tag));
                        default:
                            return null;
                    }
                }
            } else {
                throw new RuntimeException("view must have a tag");
            }
        }
        return null;
    }

    @Override // h1.e
    public final v c(h1.f fVar, View[] viewArr, int i10) {
        if (viewArr.length != 0 && f8278a.get(i10) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override // h1.e
    public final int d(String str) {
        Integer num;
        if (str == null || (num = a.f8279a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
