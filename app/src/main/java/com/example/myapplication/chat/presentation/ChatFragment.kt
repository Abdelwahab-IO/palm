package com.example.myapplication.chat.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentChatBinding


class ChatFragment : Fragment() {
    private val viewModel: ChatViewModel by viewModels()
    private var _binding: FragmentChatBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    private val adapter: MessagesAdapter by lazy { MessagesAdapter() }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        setupRecyclerView()
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeMessages()
        registerButtonClickListener()
    }

    private fun registerButtonClickListener() {
        binding.buttonPushFirstScreen.setOnClickListener {
            findNavController().navigate(R.id.action_ChatFragment_to_FirstFragment)
        }
    }

    private fun setupRecyclerView() {
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@ChatFragment.adapter
            setHasFixedSize(true)
        }
    }


    private fun observeMessages() {

        viewModel.messages.observe(viewLifecycleOwner) { messages ->
            adapter.submitList(messages)
            binding.recyclerView.scrollToPosition(adapter.itemCount - 1)

        }

    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

