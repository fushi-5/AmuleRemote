/*
 * Copyright (c) 2015. Gianluca Vegetti
 * 
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.iukonline.amule.android.amuleremote.search;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.fragment.app.Fragment;

import com.iukonline.amule.android.amuleremote.AmuleRemoteApplication;
import com.iukonline.amule.android.amuleremote.BuildConfig;
import com.iukonline.amule.android.amuleremote.R;

import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;

public class SearchInputFragment extends Fragment {

    private final static String TAG = AmuleRemoteApplication.AC_LOGTAG;
    private final static boolean DEBUG = BuildConfig.DEBUG;
    
    private final static String BUNDLE_FILE_NAME = "file_name";
    private final static String BUNDLE_SEARCH_TYPE = "search_type";
    private final static String BUNDLE_SHOW_ADVANCED = "show_advanced";
    private final static String BUNDLE_FILE_TYPE = "file_type";
    private final static String BUNDLE_EXTENSION = "extension";
    private final static String BUNDLE_MIN_SIZE = "min_size";
    private final static String BUNDLE_MIN_SIZE_DIM = "min_size_dim";
    private final static String BUNDLE_MAX_SIZE = "max_size";
    private final static String BUNDLE_MAX_SIZE_DIM = "max_size_dim";
    private final static String BUNDLE_AVAILABILITY = "availability";
    
    public interface SearchInputFragmentContainer {
        void startSearch(SearchContainer s) ;
    }
    
    AmuleRemoteApplication mApp;
    
    @InjectView(R.id.search_file_name)EditText mFileNameEdit;
    @InjectView(R.id.search_button_go) Button mGoButton;
    @InjectView(R.id.search_layout_advanced) View mAdvancedParamsLayout;
    @InjectView(R.id.search_search_type) Spinner mTypeSpinner;
    @InjectView(R.id.search_file_type) Spinner mFileTypeSpinner;
    @InjectView(R.id.search_extension) EditText mExtensionEdit;
    @InjectView(R.id.search_min_size) EditText mMinSizeEdit;
    @InjectView(R.id.search_min_size_dim) Spinner mMinSizeDimSpinner;
    @InjectView(R.id.search_max_size) EditText mMaxSizeEdit;
    @InjectView(R.id.search_max_size_dim) Spinner mMaxSizeDimSpinner;
    @InjectView(R.id.search_availability) EditText mAvailabilityEdit;
    
    MenuItem mShowAdvancedItem;
    MenuItem mHideAdvancedItem;
    
    private boolean mShowAdvanced = false;
    
    @Override
    public void onCreate(Bundle savedInstanceState) {
        mApp = (AmuleRemoteApplication) getActivity().getApplication();
        super.onCreate(savedInstanceState);
        
        setHasOptionsMenu(true);
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        
        if (mFileNameEdit != null) outState.putString(BUNDLE_FILE_NAME, mFileNameEdit.getEditableText().toString());
        if (mTypeSpinner != null) outState.putInt(BUNDLE_SEARCH_TYPE, mTypeSpinner.getSelectedItemPosition());
        if (mFileTypeSpinner != null) outState.putInt(BUNDLE_FILE_TYPE, mFileTypeSpinner.getSelectedItemPosition());
        if (mExtensionEdit != null) outState.putString(BUNDLE_EXTENSION, mExtensionEdit.getEditableText().toString());
        if (mMinSizeEdit != null) outState.putString(BUNDLE_MIN_SIZE, mMinSizeEdit.getEditableText().toString());
        if (mMinSizeDimSpinner != null) outState.putInt(BUNDLE_MIN_SIZE_DIM, mMinSizeDimSpinner.getSelectedItemPosition());
        if (mMaxSizeEdit != null) outState.putString(BUNDLE_MAX_SIZE, mMaxSizeEdit.getEditableText().toString());
        if (mMaxSizeDimSpinner != null) outState.putInt(BUNDLE_MAX_SIZE_DIM, mMaxSizeDimSpinner.getSelectedItemPosition());
        if (mAvailabilityEdit != null) outState.putString(BUNDLE_AVAILABILITY, mAvailabilityEdit.getEditableText().toString());
        if (mAdvancedParamsLayout != null) outState.putBoolean(BUNDLE_SHOW_ADVANCED, mShowAdvanced);
        
        super.onSaveInstanceState(outState);
    }


    @Override
    public void onPause() {
        
        if (mTypeSpinner != null) {
            SharedPreferences.Editor e = mApp.mSettings.edit();
            e.putLong(AmuleRemoteApplication.AC_SETTING_SEARCH_TYPE, mTypeSpinner.getSelectedItemPosition());
            e.commit();
        }

        super.onPause();
    }
    
    
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (container == null) {
            // We have different layouts, and in one of them this
            // fragment's containing frame doesn't exist.  The fragment
            // may still be created from its saved state, but there is
            // no reason to try to create its view hierarchy because it
            // won't be displayed.  Note this is not needed -- we could
            // just run the code below, where we would create and return
            // the view hierarchy; it would just never be used.
            //return null;
        }


        if (DEBUG) Log.d(TAG, "SearchInputFragment.onCreateView: Inflating view");
        View v = inflater.inflate(R.layout.frag_search_input, container, false);
        if (DEBUG) Log.d(TAG, "SearchInputFragment.onCreateView: Inflated view");

        ButterKnife.inject(this, v);

        mTypeSpinner.setAdapter(createSpinerAdapter(R.array.search_search_type_description));
        mFileTypeSpinner.setAdapter(createSpinerAdapter(R.array.search_file_type));
        mMinSizeDimSpinner.setAdapter(createSpinerAdapter(R.array.search_size_dim_description));
        mMaxSizeDimSpinner.setAdapter(createSpinerAdapter(R.array.search_size_dim_description));

        if (savedInstanceState != null) {
            
            this.setInputFields(
                            savedInstanceState.getString(BUNDLE_FILE_NAME), 
                            savedInstanceState.getInt(BUNDLE_SEARCH_TYPE),
                            savedInstanceState.getInt(BUNDLE_FILE_TYPE),
                            savedInstanceState.getString(BUNDLE_EXTENSION),
                            savedInstanceState.getString(BUNDLE_MIN_SIZE),
                            savedInstanceState.getInt(BUNDLE_MIN_SIZE_DIM),
                            savedInstanceState.getString(BUNDLE_MAX_SIZE),
                            savedInstanceState.getInt(BUNDLE_MAX_SIZE_DIM),
                            savedInstanceState.getString(BUNDLE_AVAILABILITY)
                            );
            showAdvancedParams(savedInstanceState.getBoolean(BUNDLE_SHOW_ADVANCED));
        } else {
            showAdvancedParams(false);
            mTypeSpinner.setSelection((int) mApp.mSettings.getLong(AmuleRemoteApplication.AC_SETTING_SEARCH_TYPE, 0));
        }

        return v;
    }

    private ArrayAdapter<String> createSpinerAdapter(int valueResource)  {
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                mApp,
                R.layout.part_spinner_text,
                getResources().getStringArray(valueResource)
        );
        adapter.setDropDownViewResource(R.layout.part_spinner_text_dropdown);
        return adapter;
    }
    
    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        inflater.inflate(R.menu.search_input_options, menu);
        
        mShowAdvancedItem = menu.findItem(R.id.menu_search_input_opt_show_advanced_params);
        mHideAdvancedItem = menu.findItem(R.id.menu_search_input_opt_hide_advanced_params);
        
        super.onCreateOptionsMenu(menu, inflater);
    }
    

    @Override
    public void onPrepareOptionsMenu(Menu menu) {
        if (mShowAdvancedItem != null) mShowAdvancedItem.setVisible(! mShowAdvanced);
        if (mHideAdvancedItem != null) mHideAdvancedItem.setVisible(mShowAdvanced);
        
        super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch(item.getItemId()) {
        case R.id.menu_search_input_opt_clear_input_form:
            setInputFields(null);
            return true;
        case R.id.menu_search_input_opt_show_advanced_params:
            showAdvancedParams(true);
            return true;
        case R.id.menu_search_input_opt_hide_advanced_params:
            showAdvancedParams(false);
            return true;

        default:
            return super.onOptionsItemSelected(item);
        }
        
    }

    
    private void showAdvancedParams(boolean show) {
        //mAdvancedParamsButton.setChecked(show);
        mShowAdvanced = show;
        mAdvancedParamsLayout.setVisibility(show ? View.VISIBLE : View.GONE);
        getActivity().supportInvalidateOptionsMenu();
    }


    @OnClick (R.id.search_button_go)
    public void doSearch() {
        if (DEBUG) Log.d(TAG, "SearchInputFragment.doSearch: Fetching search parameters");

        SearchContainer s = new SearchContainer();
        s.mFileName = mFileNameEdit.getText().toString();
        s.mSearchType = (byte) mTypeSpinner.getSelectedItemPosition();

                /* From include/tags/FileTags.h
                // Media values for FT_FILETYPE
                   #define ED2KFTSTR_AUDIO                 wxT("Audio")
                   #define ED2KFTSTR_VIDEO                 wxT("Video")
                   #define ED2KFTSTR_IMAGE                 wxT("Image")
                   #define ED2KFTSTR_DOCUMENT              wxT("Doc")
                   #define ED2KFTSTR_PROGRAM               wxT("Pro")
                   #define ED2KFTSTR_ARCHIVE               wxT("Arc")      // *Mule internal use only
                   #define ED2KFTSTR_CDIMAGE               wxT("Iso")      // *Mule internal use only

                   */

        switch (mFileTypeSpinner.getSelectedItemPosition()) {
            case 1:
                s.mType = "Arc";
                break;
            case 2:
                s.mType = "Audio";
                break;
            case 3:
                s.mType = "Iso";
                break;
            case 4:
                s.mType = "Image";
                break;
            case 5:
                s.mType = "Pro";
                break;
            case 6:
                s.mType = "Doc";
                break;
            case 7:
                s.mType = "Video";
                break;
        }

        String extension = mExtensionEdit.getEditableText().toString();
        if (extension.length() > 0) s.mExtension = extension;

        long minSize;
        long maxSize;
        long availability;
        try {
            minSize = Long.parseLong(mMinSizeEdit.getEditableText().toString());
            for (int i = 0; i < mMinSizeDimSpinner.getSelectedItemPosition(); i++) {
                minSize *= 1024;
            }
            s.mMinSize = minSize;
        } catch (NumberFormatException e) {
            // ignore
        }

        try {
            maxSize = Long.parseLong(mMaxSizeEdit.getEditableText().toString());
            for (int i = 0; i < mMaxSizeDimSpinner.getSelectedItemPosition(); i++) {
                maxSize *= 1024;
            }
            s.mMaxSize = maxSize;
        } catch (NumberFormatException e) {
            // ignore
        }

        try {
            availability = Long.parseLong(mAvailabilityEdit.getEditableText().toString());
            s.mAvailability = availability;
        } catch (NumberFormatException e) {
            // ignore
        }

        if (DEBUG) Log.d(TAG, "SearchInputFragment.doSearch: Starting search");
        ((SearchInputFragmentContainer) getActivity()).startSearch(s);
    }

    private void setInputFields(String fileName, int searchType, int fileType, String extension, String minSize, int minSizeDim, String maxSize, int maxSizeDim, String availability) {
        if (fileName != null) mFileNameEdit.setText(fileName);
        if (searchType >= 0) mTypeSpinner.setSelection(searchType);
        if (fileType >= 0) mFileTypeSpinner.setSelection(fileType);
        if (extension != null) mExtensionEdit.setText(extension);
        if (minSize != null) mMinSizeEdit.setText(minSize);
        if (minSizeDim >= 0) mMinSizeDimSpinner.setSelection(minSizeDim);
        if (maxSize != null) mMaxSizeEdit.setText(maxSize);
        if (maxSizeDim >= 0) mMaxSizeDimSpinner.setSelection(maxSizeDim);
        if (availability != null) mAvailabilityEdit.setText(availability);
    }

    private void setInputFields(String fileName) {
        if (fileName != null) mFileNameEdit.setText(fileName);
        mTypeSpinner.setSelection(0);
        mFileTypeSpinner.setSelection(0);
        mExtensionEdit.setText("");
        mMinSizeEdit.setText("");
        mMinSizeDimSpinner.setSelection(0);
        mMaxSizeEdit.setText("");
        mMaxSizeDimSpinner.setSelection(0);
        mAvailabilityEdit.setText("");
    }
}
